# HISAB server

One TypeScript and Fastify process uses PostgreSQL. [§4](../HISAB_Complete_Project_Research.md#4-architecture-and-implementation-stack) defines the architecture. The [nine feature modules](src/modules/README.md) reserve their route prefixes. Business requests return 404. Authentication, shop records and sync come later. The Android preview remains independent.

## Source guide

| Area | Files |
|---|---|
| Startup | [Command entry point](src/main.ts), [environment profiles](src/config.ts) and [Fastify service](src/service.ts) |
| Business logic | [Domain rules](src/domain/) and [feature modules](src/modules/README.md) |
| Database | [Migration runner](src/database.ts), [numbered SQL scripts](migrations/) and [shop calendar adapter](src/modules/shops/calendar.ts) |
| Local development | [Disposable server](tools/dev.ts) and [temporary PostgreSQL cluster](tools/local-postgres.ts) |
| Tests | [Unit tests](test/) and [PostgreSQL integration tests](integration/postgres.test.ts) |

## Start locally

Use Node 24.12.0 or later and npm. Run these PowerShell commands from the repository root.

```powershell
npm.cmd --prefix server ci --ignore-scripts
npm.cmd --prefix server run check
npm.cmd --prefix server test
```

The disposable service and PostgreSQL tests need `initdb`, `pg_ctl` and `postgres` from the same installation. Use a regular user account. The helper checks `HISAB_PG_BIN` first, then the optional Windows x64 tools below, then PATH. If you already have those tools, skip the download. Otherwise this command installs the tested portable binaries under ignored `server/local-data/` without starting a system service.

```powershell
npm.cmd --prefix server/local-data/pg install --ignore-scripts --no-audit --no-fund --save-exact @embedded-postgres/windows-x64@18.7.0-beta.19
```

Run the isolated checks with ports 3100 and 3101 free. Once they finish, start a disposable development server.

```powershell
npm.cmd --prefix server run test:postgres
npm.cmd --prefix server run dev
```

In a second terminal run `(Invoke-WebRequest http://127.0.0.1:3100/_ready).StatusCode`. A successful database query returns **204** with no body. A failed query returns 503. This probe exists only in local development and test. The authenticated check belongs to 03.07.

Press Ctrl+C for normal shutdown. The [local helper](tools/local-postgres.ts) uses a fresh temporary cluster, random passwords, loopback and a free database port for every run. It removes the cluster on normal shutdown. Forced termination may leave a temporary directory. Do not use this workflow for records you need to keep. No Docker, network service, phone or paid account is needed after downloads.

## Configured database

For a separately provisioned instance, use `npm.cmd --prefix server run migrate` to migrate and exit or `npm.cmd --prefix server start` to migrate and listen. Set `HISAB_ENV` explicitly and inject only the selected profile's secret into the process. There is no default profile or shared connection URL.

| HISAB_ENV | Local HTTP listener | Database | Login role | Password variable |
|---|---|---|---|---|
| development | 127.0.0.1:3100 | hisab_development | hisab_development_app | HISAB_DEVELOPMENT_DB_PASSWORD |
| test | 127.0.0.1:3101 | hisab_test | hisab_test_app | HISAB_TEST_DB_PASSWORD |
| release | 127.0.0.1:3102 | hisab_release | hisab_release_app | HISAB_RELEASE_DB_PASSWORD |

- Give each login its own dedicated database and unique password. The login owns that database with no superuser, role creation, database creation, replication or row-security bypass rights. Revoke database privileges from PUBLIC and prevent access to sibling databases. The migration session checks these boundaries before making changes.
- Local profiles use 127.0.0.1. Ports default to 5432. Override the selected port with `HISAB_DEVELOPMENT_DB_PORT`, `HISAB_TEST_DB_PORT` or `HISAB_RELEASE_DB_PORT`. The assigned API ports and role names are implementation choices.
- Release requires `HISAB_RELEASE_DB_HOST` and `HISAB_RELEASE_API_ORIGIN` with a remote hostname and HTTPS origin. The database client verifies TLS certificates. The loopback API listener needs a separate HTTPS ingress for deployment. Hosted service, backup destinations and actual release credentials remain future work. Keep secrets out of the repository, APK and logs.
- `test:postgres` always creates its own databases. Its release role and database are isolated local stand-ins. It never reads a hosted target from the release profile.

## Migrations

Check in immutable UTF-8 scripts under [migrations](migrations/) as `001_name.sql`, `002_name.sql` and so on. Use consecutive versions and schema-qualified objects. Keep transaction control in [the runner](src/database.ts). Never put commit, rollback or nontransactional operations in a migration. Use a direct PostgreSQL connection because the startup lock belongs to one session.

The runner records the version, filename, SHA-256 of LF-normalized SQL, database name and timestamp in `public.hisab_migrations`. The script and its entry commit together. Already recorded versions are skipped. A failed step rolls back, preserving earlier versions. Missing history files, gaps, changed scripts and mismatched database names stop startup. Restore missing original files before retrying. Add new versions for changes. Never reset a database to resolve a migration error.

## Development tools

Node runs erasable TypeScript directly. `npm.cmd --prefix server run build` type-checks without emitting JavaScript. `check` combines Biome and TypeScript. `test` runs configuration and [shared domain fixtures](../research/README.md#shared-development-fixtures) without a database. `test:postgres` exercises live PostgreSQL and Fastify. Keep [package-lock.json](package-lock.json) with [package.json](package.json). See [02.04](../docs/evidence/02.04.md) and [03.01](../docs/evidence/03.01.md) for test results.
