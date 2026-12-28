import assert from "node:assert/strict";
import test from "node:test";
import { configuration, profiles } from "../src/config.ts";

const fixture = {
  HISAB_DEVELOPMENT_DB_PASSWORD: "dummy-dev",
  HISAB_TEST_DB_PASSWORD: "dummy-test",
  HISAB_RELEASE_DB_PASSWORD: "dummy-release",
  HISAB_RELEASE_API_ORIGIN: "https://api.example.invalid",
  HISAB_RELEASE_DB_HOST: "pg.example.invalid",
};

test("each profile has its own endpoint, database and login", () => {
  const configs = profiles.map((HISAB_ENV) =>
    configuration({ ...fixture, HISAB_ENV }),
  );
  for (const values of [
    configs.map((c) => c.apiOrigin),
    configs.map((c) => c.apiPort),
    configs.map((c) => c.database.user),
    configs.map((c) => c.database.database),
    configs.map((c) => c.database.password),
  ]) {
    assert.equal(new Set<unknown>(values).size, 3);
  }
  assert.deepEqual(configs[2].database.ssl, { rejectUnauthorized: true });
  assert.equal(configs[2].database.host, fixture.HISAB_RELEASE_DB_HOST);
  for (const c of configs.slice(0, 2))
    assert.equal(c.database.host, "127.0.0.1");
});

test("unknown or incomplete profiles never inherit a generic or release password", () => {
  for (const HISAB_ENV of [undefined, "", "staging", "production"])
    assert.throws(() => configuration({ ...fixture, HISAB_ENV }));
  assert.throws(() =>
    configuration({
      HISAB_ENV: "test",
      PGPASSWORD: "dummy",
      HISAB_RELEASE_DB_PASSWORD: "dummy",
    }),
  );
  assert.throws(() =>
    configuration({
      ...fixture,
      HISAB_ENV: "development",
      HISAB_DEVELOPMENT_DB_PASSWORD: fixture.HISAB_RELEASE_DB_PASSWORD,
    }),
  );
  for (const value of ["", "0", "5432oops", "65536"])
    assert.throws(() =>
      configuration({
        ...fixture,
        HISAB_ENV: "test",
        HISAB_TEST_DB_PORT: value,
      }),
    );
});

test("release requires HTTPS and remote database settings", () => {
  const release = { ...fixture, HISAB_ENV: "release" };
  for (const value of [
    "",
    "http://api.example.invalid",
    "https://localhost",
    "https://127.0.0.1",
    "https://user@api.example.invalid",
    "https://api.example.invalid/path",
  ]) {
    assert.throws(() =>
      configuration({ ...release, HISAB_RELEASE_API_ORIGIN: value }),
    );
  }
  for (const value of [
    "",
    "127.0.0.1",
    "localhost",
    "::1",
    "/tmp",
    "postgres://example.invalid",
  ]) {
    assert.throws(() =>
      configuration({ ...release, HISAB_RELEASE_DB_HOST: value }),
    );
  }
});
