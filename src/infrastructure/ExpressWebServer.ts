import express, { Express } from "express";
import path from "node:path";
import { SportsclubController } from "../controller/sportsclubController.js";
import { SportsclubWebView } from "../view/sportsclubWebView.js";
import { WebServer } from "./WebServer.js";

export class ExpressWebServer implements WebServer {
  private readonly app: Express;
  private server: ReturnType<Express["listen"]> | null = null;

  constructor(private readonly controller: SportsclubController, private readonly view: SportsclubWebView) {
    this.app = express();
    this.app.use(express.json());
    this.app.use(express.static(path.resolve(process.cwd(), "public")));

    this.app.get("/api/sportsclub", (_request, response) => {
      const result = this.view.successVisits(this.controller.findAll());
      response.status(result.status).json(result.body);
    });

    this.app.post("/api/sportsclub", (request, response) => {
      const result = this.controller.create(request.body);
      if (!result.ok) {
        const http = this.view.operationResult(result);
        response.status(http.status).json(http.body);
        return;
      }
      const http = this.view.successCreated(result.value);
      response.status(http.status).json(http.body);
    });

    this.app.put("/api/sportsclub/:id", (request, response) => {
      const result = this.controller.update(request.params.id, request.body);
      const http = this.view.operationResult(result);
      if (result.ok) {
        response.status(http.status).json(http.body);
        return;
      }
      response.status(http.status).json(http.body);
    });

    this.app.delete("/api/sportsclub/:id", (request, response) => {
      const result = this.controller.delete(request.params.id);
      if (result.ok) {
        const http = this.view.successDeleted();
        response.status(http.status).json(http.body);
        return;
      }
      const http = this.view.operationResult(result);
      response.status(http.status).json(http.body);
    });
  }

  getApp(): Express {
    return this.app;
  }

  async start(port: number): Promise<void> {
    await new Promise<void>((resolve) => {
      this.server = this.app.listen(port, "127.0.0.1", () => resolve());
    });
  }

  async stop(): Promise<void> {
    await new Promise<void>((resolve, reject) => {
      if (!this.server) return resolve();
      this.server.close((error) => error ? reject(error) : resolve());
    });
  }
}
