# Server feature modules

Keep one Fastify service. Group routes, request validation and PostgreSQL operations by feature under `modules/<name>/`. Start with auth, shops, products, customers, sales, inventory, baki, cashbook and sync as those features are built.

Authenticate the operator and check shop access on the server before reading or changing data. Pass validated values into [domain functions](../domain). The domain has no access to requests, database clients or environment settings. Keep transactions and duplicate protection in the service around those calls.

[The registry](index.ts) mounts the nine §4 modules in [one Fastify service](../service.ts). Each module currently uses the same 404 handler for its reserved namespace. Replace that module’s export with a Fastify plugin when its authenticated feature is implemented. Keep the public type and domain contract separate from [database startup and migrations](../database.ts).
