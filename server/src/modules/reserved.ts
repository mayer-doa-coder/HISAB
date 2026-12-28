import type { FastifyPluginAsync } from "fastify";

// Reserve an encapsulated namespace without advertising unfinished business APIs.
export const reserved: FastifyPluginAsync = async (app) => {
  app.setNotFoundHandler((_request, reply) =>
    reply.code(404).send({ error: "Not found" }),
  );
};
