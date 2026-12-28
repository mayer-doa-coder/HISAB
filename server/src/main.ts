import { configuration } from "./config.ts";
import { migrate, openDatabase } from "./database.ts";
import { onShutdown, startService } from "./service.ts";

try {
  const config = configuration(process.env);
  if (process.argv[2] === "--migrate-only") {
    const pool = openDatabase(config);
    try {
      console.log("Migrations", await migrate(pool, config));
    } finally {
      await pool.end();
    }
  } else {
    const { app, changes, address } = await startService(config);
    onShutdown(() => app.close());
    console.log("Migrations", changes);
    console.log("HISAB listening on", address);
  }
} catch {
  // Driver errors and PostgreSQL DETAIL fields can include sensitive values.
  console.error(
    "HISAB startup failed. Check the environment, database access, migration history and port.",
  );
  process.exitCode = 1;
}
