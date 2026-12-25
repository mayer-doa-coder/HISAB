# Server

The Android launcher runs without a server. [Domain functions](src/domain/low-stock.ts) run independently of [feature modules](src/modules/README.md). Task 02.04 will introduce the local Fastify service, PostgreSQL migrations and startup checks.

## Development tools

From the repository root, run `npm --prefix server ci --ignore-scripts` and then `npm --prefix server run check`. On Windows use `npm.cmd` if PowerShell blocks npm scripts. Node 24.12.0 and npm 11.11.0 were used for 02.02.

Run `npm --prefix server test` with Node 24 to execute the TypeScript domain cases using Node's built-in test runner. This step needs no installed server packages. It exercises behavior without a separate type check.

Biome 2.6.11 checks formatting and lint in the two configuration files, top-level TypeScript and code under `src/`, `test/` and `tests/`. Run `npm --prefix server run format` to apply formatting or `npm --prefix server run lint` for lint alone. Only development tools are installed. Keep [package-lock.json](package-lock.json) with [package.json](package.json).

## Planned service

Follow [§4](../HISAB_Complete_Project_Research.md#4-architecture-and-implementation-stack) for one service with domain logic and modules for auth, shops, products, customers, sales, inventory, baki, cashbook and sync. Keep local testing isolated from release data and credentials.
