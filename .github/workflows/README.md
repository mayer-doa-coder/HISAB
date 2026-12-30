# Continuous integration

The [Android checks workflow](android.yml) runs on pull requests and pushes to `main` that change Android sources, shared fixture CSVs, Android check scripts, formatting rules or the workflow itself. It can also be started from **Actions → Android checks → Run workflow**. The workflow must be in GitHub for hosted runs. Local verification is described in [Android checks](../../scripts/README.md#android).

The standard Ubuntu runner uses JDK 21, Android SDK 36, Build-Tools 36.0.0 and Python 3. Each run cleans generated output, checks both translations, runs ktlint, Android lint and JUnit tests, builds debug, preview, unsigned release and preview test APKs and verifies all three identities and preview isolation. The PV04 regression tests remove keys only in disposable copies. A failing step stops the job.

Select **Run the Compose suite on an Android 8.0 emulator** for an on-demand device run. This uses the same isolated preview as [local device checks](../../android/README.md#test-navigation-on-android-80). Routine runs compile the instrumentation suite. Physical device checks and owner reviews remain separate.

## Server checks

The [server workflow](server.yml) runs on pull requests and pushes to `main` that change `server/`, shared fixture CSVs, `.editorconfig`, `.gitattributes` or the server workflow itself. Shared fixture and formatting changes trigger both workflows. For a manual repeat, use **Actions → Server checks → Run workflow** once the file is on the default branch.

1. Use the standard Ubuntu 24.04 runner and Node 24.12.0. Run a locked `npm ci` from `server/` with dependency install scripts disabled.
2. Run `npm run check` for Biome formatting, lint and strict TypeScript. Node executes the TypeScript source directly. The build check uses `tsc --noEmit`.
3. Run `npm test` for configuration and isolated domain cases, including the same arithmetic, business-day and low-stock CSVs used by Kotlin.
4. Use the runner's PostgreSQL 16 tools for `npm run test:postgres`. The [test helper](../../server/tools/local-postgres.ts) initializes a fresh loopback cluster on a free port with temporary passwords. The [suite](../../server/integration/postgres.test.ts) checks separate local roles and databases, migration history and recovery, and Fastify startup. Leave the system PostgreSQL service stopped. No external database URL, repository secret or hosted release connection is needed.

Follow [local server checks](../../server/README.md#start-locally) to reproduce the commands. A failure stops the job. If the PostgreSQL version changes on the runner, review the binary path and rerun the integration checks before accepting the change.

## Verification and cost

Both workflows use read-only repository access, pinned actions and synthetic fixtures. They have separate concurrency groups, no signing secrets, deployments or artifact uploads. Keep the public project on standard runners at $0. Record each successful run URL and its commit in [02.08 evidence](../../docs/evidence/02.08.md). Check the revision when reviewing results, especially if a path filter skipped one workflow.
