import { execFileSync } from "node:child_process";
import { randomBytes } from "node:crypto";
import { existsSync } from "node:fs";
import { mkdtemp, realpath, rm, writeFile } from "node:fs/promises";
import { createServer } from "node:net";
import { tmpdir } from "node:os";
import { basename, dirname, join } from "node:path";
import { Client } from "pg";
import { configuration, type Profile, profiles } from "../src/config.ts";

const host = "127.0.0.1";

async function freePort() {
  const probe = createServer();
  await new Promise<void>((resolve, reject) =>
    probe.once("error", reject).listen(0, host, resolve),
  );
  const address = probe.address();
  await new Promise<void>((resolve) => probe.close(() => resolve()));
  if (!address || typeof address === "string")
    throw new Error("No local database port");
  return address.port;
}

function binary(name: string) {
  const file = process.platform === "win32" ? `${name}.exe` : name;
  if (process.env.HISAB_PG_BIN) return join(process.env.HISAB_PG_BIN, file);
  if (process.platform === "win32") {
    const portable = join(
      import.meta.dirname,
      "../local-data/pg/node_modules/@embedded-postgres/windows-x64/native/bin",
      file,
    );
    if (existsSync(portable)) return portable;
  }
  return file;
}

// Build only inside a new temporary directory. Never accept a database URL,
// user-supplied data path or existing server as the integration target.
export async function localPostgres() {
  const base = await realpath(tmpdir());
  const port = await freePort();
  const root = await mkdtemp(join(base, "hisab-pg-"));
  const data = join(root, "data");
  const passfile = join(root, "password");
  const password = randomBytes(32).toString("hex");
  let started = false;
  const admin = new Client({
    host,
    port,
    user: "postgres",
    database: "postgres",
    password,
    ssl: false,
    connectionTimeoutMillis: 5000,
  });
  const env: NodeJS.ProcessEnv = {};
  async function close() {
    await admin.end();
    if (started) {
      execFileSync(binary("pg_ctl"), ["-D", data, "-m", "fast", "-w", "stop"], {
        stdio: "pipe",
      });
      started = false;
    }
    const target = await realpath(root);
    if (
      dirname(target) !== base ||
      !/^hisab-pg-[a-zA-Z0-9]{6}$/.test(basename(target))
    )
      throw new Error("Unexpected temporary directory");
    await rm(target, { recursive: true, maxRetries: 4, retryDelay: 200 });
  }
  try {
    await writeFile(passfile, `${password}\n`, { mode: 0o600, flag: "wx" });
    execFileSync(
      binary("initdb"),
      [
        "-D",
        data,
        "-U",
        "postgres",
        "--auth=scram-sha-256",
        "--no-locale",
        "--encoding=UTF8",
        "--pwfile",
        passfile,
      ],
      { stdio: "pipe" },
    );
    await rm(passfile);
    // On Windows the server inherits pg_ctl's handles. Pipes would keep the caller waiting.
    execFileSync(
      binary("pg_ctl"),
      [
        "-D",
        data,
        "-l",
        join(root, "server.log"),
        "-o",
        // Use TCP only. Ubuntu's system socket directory belongs to the service account.
        `-h ${host} -p ${port} -c unix_socket_directories= -c log_min_error_statement=panic -c log_statement=none`,
        "-w",
        "start",
      ],
      { stdio: "ignore" },
    );
    started = true;
    await admin.connect();
    for (const profile of profiles) {
      const db = `hisab_${profile}`;
      const key = `HISAB_${profile.toUpperCase()}_`;
      // Identifiers are fixed above. The only interpolated secret is ephemeral hex.
      const secret = randomBytes(32).toString("hex");
      env[`${key}DB_PASSWORD`] = secret;
      env[`${key}DB_PORT`] = String(port);
      await admin.query(`CREATE ROLE ${db}_app LOGIN PASSWORD '${secret}'`);
      await admin.query(`CREATE DATABASE ${db} OWNER ${db}_app`);
      await admin.query(`REVOKE ALL ON DATABASE ${db} FROM PUBLIC`);
    }
    const config = (profile: Exclude<Profile, "release">) =>
      configuration({ ...env, HISAB_ENV: profile });
    return { admin, config, close, root };
  } catch (error) {
    await close();
    if (error instanceof Error && "stderr" in error)
      throw new Error("Check local PostgreSQL initdb and pg_ctl tools");
    throw error;
  }
}
