import assert from "node:assert/strict";
import { copyFile, mkdir, writeFile } from "node:fs/promises";
import { join, sep } from "node:path";
import test from "node:test";
import { pathToFileURL } from "node:url";
import { Temporal } from "@js-temporal/polyfill";
import { loadMigrations, migrate, openDatabase } from "../src/database.ts";
import { modules } from "../src/modules/index.ts";
import {
  createCalendar,
  loadCalendar,
  scheduleStart,
} from "../src/modules/shops/calendar.ts";
import { startService } from "../src/service.ts";
import { localPostgres } from "../tools/local-postgres.ts";

test("02.04 isolated PostgreSQL cluster", async (t) => {
  const cluster = await localPostgres();
  const dev = cluster.config("development");
  const target = cluster.config("test");
  const testPool = openDatabase(target);
  const devPool = openDatabase(dev);
  t.after(async () => {
    await Promise.all([testPool.end(), devPool.end()]);
    await cluster.close();
  });
  const versions = async () =>
    (
      await testPool.query(
        "SELECT version,filename,digest,applied_at FROM public.hisab_migrations ORDER BY version",
      )
    ).rows;
  const absent = async (name: string) =>
    (await testPool.query("SELECT to_regclass($1) IS NULL AS missing", [name]))
      .rows[0].missing;
  const steps = await loadMigrations();
  const total = steps.length;

  await t.test(
    "all three roles can connect only to their own HISAB database",
    async () => {
      const result = await cluster.admin.query(`
      SELECT rolname, datname, has_database_privilege(r.oid, d.oid, 'CONNECT') AS allowed
      FROM pg_roles r CROSS JOIN pg_database d
      WHERE rolname LIKE 'hisab%app' AND datname LIKE 'hisab%'`);
      assert.equal(result.rows.length, 9);
      for (const row of result.rows)
        assert.equal(row.allowed, row.rolname === `${row.datname}_app`);
    },
  );

  await t.test(
    "wrong passwords, cross-profile connections and a mismatched pool fail before DDL",
    async () => {
      assert.ok(await absent("public.hisab_migrations"));
      for (const database of ["hisab_development", "hisab_release"]) {
        const foreign = openDatabase({
          ...target,
          database: { ...target.database, database },
        });
        try {
          await assert.rejects(foreign.query("SELECT 1"), { code: "42501" });
        } finally {
          await foreign.end();
        }
      }
      const wrong = openDatabase({
        ...target,
        database: { ...target.database, password: dev.database.password },
      });
      try {
        await assert.rejects(wrong.query("SELECT 1"), { code: "28P01" });
      } finally {
        await wrong.end();
      }
      await assert.rejects(migrate(testPool, dev), /Unsafe database/);
      await cluster.admin.query(
        "GRANT CONNECT ON DATABASE hisab_test TO PUBLIC",
      );
      try {
        await assert.rejects(migrate(testPool, target), /Unsafe database/);
      } finally {
        await cluster.admin.query(
          "REVOKE CONNECT ON DATABASE hisab_test FROM PUBLIC",
        );
      }
      await cluster.admin.query(
        "GRANT CONNECT ON DATABASE hisab_release TO hisab_test_app",
      );
      try {
        await assert.rejects(migrate(testPool, target), /Unsafe database/);
      } finally {
        await cluster.admin.query(
          "REVOKE CONNECT ON DATABASE hisab_release FROM hisab_test_app",
        );
      }
      assert.ok(await absent("public.hisab_migrations"));
    },
  );

  await t.test(
    "clean startup migrates before serving HTTP and exposes no business operations",
    async () => {
      const { app, address, changes } = await startService(target);
      try {
        assert.deepEqual(changes, { applied: total, skipped: 0 });
        assert.equal(address, target.apiOrigin);
        const response = await fetch(`${address}/_ready`);
        assert.equal(response.status, 204);
        assert.equal(await response.text(), "");
        assert.deepEqual(Object.keys(modules).sort(), [
          "auth",
          "baki",
          "cashbook",
          "customers",
          "inventory",
          "products",
          "sales",
          "shops",
          "sync",
        ]);
        for (const name of Object.keys(modules)) {
          const result = await fetch(`${address}/${name}/unimplemented`, {
            method: "POST",
          });
          assert.equal(result.status, 404);
          assert.deepEqual(await result.json(), { error: "Not found" });
        }
      } finally {
        await app.close();
      }
    },
  );

  await t.test(
    "completed versions are skipped with original records and effects intact",
    async () => {
      const before = await versions();
      assert.deepEqual(
        before.map((r) => r.version),
        steps.map((s) => s.version),
      );
      assert.deepEqual(await migrate(testPool, target), {
        applied: 0,
        skipped: total,
      });
      assert.deepEqual(await versions(), before);
      assert.equal(
        (
          await testPool.query(
            "SELECT to_regnamespace('hisab') IS NOT NULL AS installed",
          )
        ).rows[0].installed,
        true,
      );
      const { app, changes } = await startService(target);
      try {
        assert.deepEqual(changes, { applied: 0, skipped: total });
      } finally {
        await app.close();
      }
    },
  );

  await t.test(
    "development starts independently and concurrent migrations apply each version once",
    async () => {
      assert.equal(
        (
          await devPool.query(
            "SELECT to_regclass('public.hisab_migrations') IS NULL AS clean",
          )
        ).rows[0].clean,
        true,
      );
      const results = await Promise.all([
        migrate(devPool, dev),
        migrate(devPool, dev),
      ]);
      assert.deepEqual(
        results.map((r) => r.applied).sort((a, b) => a - b),
        [0, total],
      );
      const { app, address } = await startService(dev);
      try {
        assert.equal(address, dev.apiOrigin);
        assert.equal((await fetch(`${address}/_ready`)).status, 204);
      } finally {
        await app.close();
      }
    },
  );

  await t.test(
    "shop cutoffs survive reload and stay isolated across shops and environments",
    async () => {
      const now = Temporal.Instant.from("2026-12-21T19:00Z");
      const client = await testPool.connect();
      try {
        await client.query("BEGIN");
        await client.query(
          "INSERT INTO hisab.shop_settings (shop_id,timezone) VALUES ('a','Asia/Dhaka')",
        );
        await createCalendar(client, "b", "Asia/Dhaka", "04:00");
        await scheduleStart(client, "a", now, "2026-12-23", "04:00");
        await assert.rejects(
          scheduleStart(client, "a", now, "2026-12-22", "05:00"),
          RangeError,
        );
        await client.query("COMMIT");
      } catch (error) {
        await client.query("ROLLBACK");
        throw error;
      } finally {
        client.release();
      }
      await migrate(testPool, target);
      const a = await loadCalendar(testPool, "a");
      const b = await loadCalendar(testPool, "b");
      assert.equal(a.dateEvent(now).businessDate, "2026-12-22");
      assert.equal(b.dateEvent(now).businessDate, "2026-12-21");
      assert.equal(
        a.dateEvent(now.add({ hours: 24 })).businessDate,
        "2026-12-22",
      );
      assert.equal(
        a.dateEvent(now.add({ hours: 27 })).businessDate,
        "2026-12-23",
      );
      const defaults = await testPool.query(
        "SELECT currency, amount_warning_poisha, quantity_warning_scaled FROM hisab.shop_settings WHERE shop_id='a'",
      );
      assert.deepEqual(defaults.rows, [
        {
          currency: "BDT",
          amount_warning_poisha: "10000000",
          quantity_warning_scaled: "1000000",
        },
      ]);
      await assert.rejects(loadCalendar(devPool, "a"), RangeError);
      await assert.rejects(
        testPool.query(
          "INSERT INTO hisab.shop_day_changes VALUES ('a','2026-12-23','08:00')",
        ),
        { code: "23505" },
      );
      await assert.rejects(
        testPool.query(
          "INSERT INTO hisab.shop_day_changes VALUES ('a','2026-12-24','24:00')",
        ),
        { code: "23514" },
      );
    },
  );

  const folder = join(cluster.root, "sql");
  await mkdir(folder);
  const url = pathToFileURL(folder + sep);
  for (const { file } of steps)
    await copyFile(
      new URL(`../migrations/${file}`, import.meta.url),
      join(folder, file),
    );
  const next = String(total + 1).padStart(3, "0");
  const probe = join(folder, `${next}_probe.sql`);
  await t.test(
    "failure rolls back DDL and version together, corrected retry preserves prior data",
    async () => {
      const before = await versions();
      await testPool.query(
        "CREATE TABLE hisab.fixture(id integer PRIMARY KEY); INSERT INTO hisab.fixture VALUES (42)",
      );
      const sql = "CREATE TABLE hisab.probe(id integer PRIMARY KEY);";
      await writeFile(probe, `${sql} SELECT 1 / 0;`);
      await assert.rejects(migrate(testPool, target, url), { code: "22012" });
      assert.ok(await absent("hisab.probe"));
      assert.deepEqual(await versions(), before);
      await writeFile(probe, sql);
      assert.deepEqual(await migrate(testPool, target, url), {
        applied: 1,
        skipped: total,
      });
      assert.equal(await absent("hisab.probe"), false);
      assert.deepEqual(
        (await testPool.query("SELECT id FROM hisab.fixture")).rows,
        [{ id: 42 }],
      );
      assert.deepEqual(await migrate(testPool, target, url), {
        applied: 0,
        skipped: total + 1,
      });
    },
  );

  await t.test(
    "missing, modified and out-of-order files cannot reset a database",
    async () => {
      const before = await versions();
      await assert.rejects(migrate(testPool, target), /history mismatch/);
      await writeFile(probe, "SELECT 1;");
      await assert.rejects(migrate(testPool, target, url), /history mismatch/);
      await writeFile(
        join(folder, `${String(total + 3).padStart(3, "0")}_gap.sql`),
        "SELECT 1;",
      );
      await assert.rejects(migrate(testPool, target, url), /consecutive/);
      assert.deepEqual(await versions(), before);
      assert.equal(await absent("hisab.probe"), false);
      await assert.rejects(startService(target), /history mismatch/);
    },
  );
});
