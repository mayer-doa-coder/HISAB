import Fastify from "fastify";
import type { Config } from "./config.ts";
import { migrate, openDatabase } from "./database.ts";
import { modules } from "./modules/index.ts";

export async function startService(config: Config) {
  const pool = openDatabase(config);
  const app = Fastify({ logger: false, exposeHeadRoutes: false });
  app.addHook("onClose", async () => {
    await pool.end();
  });
  try {
    const changes = await migrate(pool, config);
    for (const [name, plugin] of Object.entries(modules)) {
      app.register(plugin, { prefix: `/${name}` });
    }
    // Loopback smoke probe only. The authenticated check belongs to 03.07.
    if (config.profile !== "release") {
      app.get("/_ready", async (_request, reply) => {
        try {
          await pool.query("SELECT 1");
          return reply.code(204).send();
        } catch {
          return reply.code(503).send();
        }
      });
    }
    const address = await app.listen({
      host: "127.0.0.1",
      port: config.apiPort,
    });
    return { app, changes, address };
  } catch (error) {
    await app.close();
    throw error;
  }
}

export function onShutdown(close: () => Promise<void>) {
  let stopping = false;
  const stop = async () => {
    if (stopping) return;
    stopping = true;
    try {
      await close();
    } catch {
      console.error("Server shutdown failed");
      process.exitCode = 1;
    }
  };
  process.once("SIGINT", stop);
  process.once("SIGTERM", stop);
}
