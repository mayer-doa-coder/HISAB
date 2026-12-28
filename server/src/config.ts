import type { PoolConfig } from "pg";

export const profiles = ["development", "test", "release"] as const;
export type Profile = (typeof profiles)[number];

function port(input: string) {
  const value = Number(input);
  if (
    !/^\d+$/.test(input) ||
    !Number.isInteger(value) ||
    value < 1 ||
    value > 65535
  )
    throw new Error("Invalid port");
  return value;
}

function required(value: string | undefined, key: string) {
  if (!value?.trim()) throw new Error(`Missing ${key}`);
  return value;
}

export function configuration(env: NodeJS.ProcessEnv) {
  const profile = env.HISAB_ENV;
  if (profile !== "development" && profile !== "test" && profile !== "release")
    throw new Error("Set HISAB_ENV to development, test or release");
  const prefix = `HISAB_${profile.toUpperCase()}_`;
  const password = required(
    env[`${prefix}DB_PASSWORD`],
    `${prefix}DB_PASSWORD`,
  );
  for (const other of profiles) {
    if (
      other !== profile &&
      env[`HISAB_${other.toUpperCase()}_DB_PASSWORD`] === password
    )
      throw new Error("Database credentials must be distinct");
  }

  const dbName = `hisab_${profile}`;
  const release = profile === "release";
  const apiPort =
    profile === "development" ? 3100 : profile === "test" ? 3101 : 3102;
  const apiOrigin = release
    ? new URL(
        required(env.HISAB_RELEASE_API_ORIGIN, "HISAB_RELEASE_API_ORIGIN"),
      )
    : new URL(`http://127.0.0.1:${apiPort}`);
  const host = release
    ? required(env.HISAB_RELEASE_DB_HOST, "HISAB_RELEASE_DB_HOST")
    : "127.0.0.1";
  if (
    release &&
    (apiOrigin.protocol !== "https:" ||
      apiOrigin.href !== `${apiOrigin.origin}/` ||
      !isRemoteName(apiOrigin.hostname) ||
      !isRemoteName(host))
  )
    throw new Error(
      "Release requires a remote HTTPS origin and database hostname",
    );

  const database: PoolConfig = {
    host,
    port: port(env[`${prefix}DB_PORT`] ?? "5432"),
    user: `${dbName}_app`,
    database: dbName,
    password,
    ssl: release ? { rejectUnauthorized: true } : false,
    max: 5,
    connectionTimeoutMillis: 5000,
    options: "-c search_path=pg_catalog,public",
  };
  return { profile, apiOrigin: apiOrigin.origin, apiPort, database } as const;
}

function isRemoteName(name: string) {
  return (
    /^(?:[a-z0-9-]+\.)+[a-z][a-z0-9-]*$/i.test(name) &&
    !name.toLowerCase().endsWith(".localhost")
  );
}

export type Config = ReturnType<typeof configuration>;
