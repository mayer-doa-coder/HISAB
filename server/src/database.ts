import { createHash } from "node:crypto";
import { readdir, readFile } from "node:fs/promises";
import { Pool, type PoolClient } from "pg";
import { type Config, profiles } from "./config.ts";

export function openDatabase(config: Config) {
  const pool = new Pool(config.database);
  pool.on("error", () => console.error("Idle database connection lost"));
  return pool;
}

async function checkIdentity(client: PoolClient, config: Config) {
  const {
    rows: [identity],
  } = await client.query(
    `
 SELECT current_database() AS db, current_user AS role,
        rolsuper OR rolcreatedb OR rolcreaterole OR rolbypassrls OR rolreplication AS privileged,
        EXISTS (SELECT 1 FROM pg_database d,
                       aclexplode(coalesce(d.datacl, acldefault('d', d.datdba))) a
                WHERE d.datname = current_database() AND a.grantee = 0
                AND a.privilege_type = 'CONNECT') AS public_access,
        EXISTS (SELECT 1 FROM pg_database
                WHERE datname = ANY($1::text[]) AND datname <> current_database()
                AND has_database_privilege(oid, 'CONNECT')) AS crosses_profiles
 FROM pg_roles WHERE rolname = current_user`,
    [profiles.map((p) => `hisab_${p}`)],
  );
  if (
    identity?.db !== `hisab_${config.profile}` ||
    identity.role !== `hisab_${config.profile}_app` ||
    identity.privileged ||
    identity.public_access ||
    identity.crosses_profiles
  )
    throw new Error("Unsafe database identity or access");
}

export async function loadMigrations(
  directory = new URL("../migrations/", import.meta.url),
) {
  const files = (await readdir(directory))
    .filter((file) => file.endsWith(".sql"))
    .sort();
  if (!files.length) throw new Error("No SQL migrations found");
  return Promise.all(
    files.map(async (file, i) => {
      const version = i + 1;
      if (
        !/^\d{3}_[a-z][a-z0-9_]*\.sql$/.test(file) ||
        Number(file.slice(0, 3)) !== version
      )
        throw new Error("Migration numbers must be consecutive from 001");
      const sql = (await readFile(new URL(file, directory), "utf8")).replaceAll(
        "\r\n",
        "\n",
      );
      if (!sql.trim()) throw new Error("Empty migration");
      return {
        version,
        file,
        sql,
        digest: createHash("sha256").update(sql).digest("hex"),
      };
    }),
  );
}

// Serialize concurrent starts on a dedicated session. Destroy it to release
// the session lock even when a query, rollback or the connection itself fails.
export async function migrate(pool: Pool, config: Config, directory?: URL) {
  const steps = await loadMigrations(directory);
  const client = await pool.connect();
  try {
    await checkIdentity(client, config);
    await client.query("SET lock_timeout = '10s'");
    await client.query("SELECT pg_advisory_lock(72491204)");
    await client.query(`CREATE TABLE IF NOT EXISTS public.hisab_migrations (
    version integer PRIMARY KEY CHECK(version > 0),
    filename text UNIQUE NOT NULL,
    digest text NOT NULL,
    database_name name NOT NULL DEFAULT current_database(),
    applied_at timestamptz NOT NULL DEFAULT now()
  )`);
    const { rows } = await client.query(
      "SELECT version, filename, digest, database_name FROM public.hisab_migrations ORDER BY version",
    );
    for (const [i, row] of rows.entries()) {
      const step = steps[i];
      if (
        !step ||
        row.version !== step.version ||
        row.filename !== step.file ||
        row.digest !== step.digest ||
        row.database_name !== config.database.database
      )
        throw new Error("Migration history mismatch");
    }
    for (const step of steps.slice(rows.length)) {
      await client.query("BEGIN");
      try {
        await client.query(step.sql);
        await client.query(
          "INSERT INTO public.hisab_migrations(version,filename,digest) VALUES ($1,$2,$3)",
          [step.version, step.file, step.digest],
        );
        await client.query("COMMIT");
      } catch (error) {
        await client.query("ROLLBACK");
        throw error;
      }
    }
    return { applied: steps.length - rows.length, skipped: rows.length };
  } finally {
    client.release(true);
  }
}
