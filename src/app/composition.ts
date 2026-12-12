import path from "node:path";
import fs from "node:fs";
import { Membership } from "../domain/Membership.js";
import { AccessControlSystem } from "../domain/AccessControlSystem.js";
import { VisitService } from "../domain/VisitService.js";
import { SportsclubController } from "../controller/sportsclubController.js";
import { SportsclubWebView } from "../view/sportsclubWebView.js";
import { SqliteVisitPersistenceService } from "../persistence/SqliteVisitPersistenceService.js";
import { ExpressWebServer } from "../infrastructure/ExpressWebServer.js";

export function compose(databasePath = path.resolve(process.cwd(), "data", "sportsclub.sqlite"), membership = Membership.active()) {
  fs.mkdirSync(path.dirname(databasePath), { recursive: true });
  const persistence = new SqliteVisitPersistenceService(databasePath);
  const accessControl = new AccessControlSystem(membership);
  const visitService = new VisitService(persistence, accessControl);
  const controller = new SportsclubController(visitService);
  const view = new SportsclubWebView();
  const server = new ExpressWebServer(controller, view);
  return { persistence, controller, view, server };
}
