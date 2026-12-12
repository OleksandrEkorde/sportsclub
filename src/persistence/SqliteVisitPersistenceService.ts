import Database from "better-sqlite3";
import fs from "node:fs";
import path from "node:path";
import { Visit } from "../domain/Visit.js";
import { VisitPersistenceService } from "./VisitPersistenceService.js";

export class SqliteVisitPersistenceService implements VisitPersistenceService {
  private readonly database: Database.Database;

  constructor(databasePath: string) {
    fs.mkdirSync(path.dirname(databasePath), { recursive: true });
    this.database = new Database(databasePath);
    this.database.exec(`
      CREATE TABLE IF NOT EXISTS visits (
        visitId TEXT PRIMARY KEY,
        visitDate TEXT NOT NULL
      )
    `);
  }

  findAll(): Visit[] {
    const rows = this.database.prepare("SELECT visitId, visitDate FROM visits ORDER BY visitId").all() as Array<{ visitId: string; visitDate: string }>;
    return rows.map((row) => new Visit(row.visitId, row.visitDate));
  }

  findById(visitId: string): Visit | null {
    const row = this.database.prepare("SELECT visitId, visitDate FROM visits WHERE visitId = ?").get(visitId) as { visitId: string; visitDate: string } | undefined;
    return row ? new Visit(row.visitId, row.visitDate) : null;
  }

  save(visit: Visit): boolean {
    const result = this.database.prepare("INSERT INTO visits (visitId, visitDate) VALUES (?, ?)").run(visit.visitId, visit.visitDate);
    return result.changes === 1;
  }

  update(visitId: string, visitDate: string): boolean {
    const result = this.database.prepare("UPDATE visits SET visitDate = ? WHERE visitId = ?").run(visitDate, visitId);
    return result.changes === 1;
  }

  delete(visitId: string): boolean {
    const result = this.database.prepare("DELETE FROM visits WHERE visitId = ?").run(visitId);
    return result.changes === 1;
  }

  close(): void {
    this.database.close();
  }
}
