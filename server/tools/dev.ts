import { onShutdown, startService } from "../src/service.ts";
import { localPostgres } from "./local-postgres.ts";

const cluster = await localPostgres();
try {
  const { app, address } = await startService(cluster.config("development"));
  onShutdown(async () => {
    try {
      await app.close();
    } finally {
      await cluster.close();
    }
  });
  console.log("Disposable HISAB development service", address);
} catch {
  await cluster.close();
  console.error("Could not start development service");
  process.exitCode = 1;
}
