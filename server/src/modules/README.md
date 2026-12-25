# Server feature modules

Keep one Fastify service. Group routes, request validation and PostgreSQL operations by feature under `modules/<name>/`. Start with auth, shops, products, customers, sales, inventory, baki, cashbook and sync as those features are built.

Authenticate the operator and check shop access on the server before reading or changing data. Pass validated values into [domain functions](../domain). The domain has no access to requests, database clients or environment settings. Keep transactions and duplicate protection in the service around those calls.

HTTP routes, database setup and migrations begin in task 02.04.
