import fs from "node:fs";
import os from "node:os";
import path from "node:path";
import { afterEach, describe, expect, it } from "vitest";
import { Visit } from "../../src/domain/Visit.js";
import { SqliteVisitPersistenceService } from "../../src/persistence/SqliteVisitPersistenceService.js";

let services: SqliteVisitPersistenceService[] = [];

afterEach(() => {
  services.forEach((service) => service.close());
  services = [];
});

describe("SQLite visit persistence", () => {
  it("creates, updates and deletes a visit", () => {
    const directory = fs.mkdtempSync(path.join(os.tmpdir(), "sportsclub-"));
    const databasePath = path.join(directory, "visits.sqlite");
    const service = new SqliteVisitPersistenceService(databasePath);
    services.push(service);

    expect(service.save(new Visit("V1", "2026-12-12"))).toBe(true);
    expect(service.findAll()).toHaveLength(1);
    expect(service.update("V1", "2026-12-13")).toBe(true);
    expect(service.findById("V1")?.visitDate).toBe("2026-12-13");
    expect(service.delete("V1")).toBe(true);
    expect(service.findAll()).toHaveLength(0);
  });
});
