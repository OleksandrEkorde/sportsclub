import fs from "node:fs";
import os from "node:os";
import path from "node:path";
import { describe, expect, it } from "vitest";
import { Visit } from "../../src/domain/Visit.js";
import { SqliteVisitPersistenceService } from "../../src/persistence/SqliteVisitPersistenceService.js";

describe("Migration persistence parity", () => {
  it("keeps visitId unchanged and data available after reopening", () => {
    const directory = fs.mkdtempSync(path.join(os.tmpdir(), "sportsclub-restart-"));
    const databasePath = path.join(directory, "visits.sqlite");

    const first = new SqliteVisitPersistenceService(databasePath);
    first.save(new Visit("V1", "2026-12-12"));
    first.update("V1", "2026-12-13");
    first.close();

    const reopened = new SqliteVisitPersistenceService(databasePath);
    expect(reopened.findById("V1")).toEqual(new Visit("V1", "2026-12-13"));
    reopened.close();
  });
});
