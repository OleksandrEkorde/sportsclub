import { describe, expect, it } from "vitest";
import { AccessControlSystem } from "../../src/domain/AccessControlSystem.js";
import { Membership } from "../../src/domain/Membership.js";
import { Visit } from "../../src/domain/Visit.js";
import { VisitService } from "../../src/domain/VisitService.js";
import { VisitPersistenceService } from "../../src/persistence/VisitPersistenceService.js";

class InMemoryVisitPersistenceService implements VisitPersistenceService {
  private readonly visits = new Map<string, Visit>();

  findAll(): Visit[] {
    return Array.from(this.visits.values());
  }

  findById(visitId: string): Visit | null {
    return this.visits.get(visitId) ?? null;
  }

  save(visit: Visit): boolean {
    if (this.visits.has(visit.visitId)) return false;
    this.visits.set(visit.visitId, visit);
    return true;
  }

  update(visitId: string, visitDate: string): boolean {
    if (!this.visits.has(visitId)) return false;
    this.visits.set(visitId, new Visit(visitId, visitDate));
    return true;
  }

  delete(visitId: string): boolean {
    return this.visits.delete(visitId);
  }
}

function createService(membership = Membership.active()) {
  const persistence = new InMemoryVisitPersistenceService();
  return {
    persistence,
    service: new VisitService(persistence, new AccessControlSystem(membership))
  };
}

describe("VisitService with in-memory persistence", () => {
  it("adds a visit without using SQLite", () => {
    const { persistence, service } = createService();

    const result = service.create({ visitId: "V1", visitDate: "2026-12-12" });

    expect(result).toEqual({ ok: true, value: new Visit("V1", "2026-12-12") });
    expect(persistence.findAll()).toEqual([new Visit("V1", "2026-12-12")]);
  });

  it("rejects a duplicate visitId as INVALID without changing the existing visit", () => {
    const { persistence, service } = createService();
    service.create({ visitId: "V1", visitDate: "2026-12-12" });

    const result = service.create({ visitId: "V1", visitDate: "2026-12-13" });

    expect(result).toMatchObject({ ok: false, code: "INVALID" });
    expect(persistence.findAll()).toEqual([new Visit("V1", "2026-12-12")]);
  });

  it("updates only the visitDate", () => {
    const { persistence, service } = createService();
    service.create({ visitId: "V1", visitDate: "2026-12-12" });

    const result = service.update("V1", { visitDate: "2026-12-13" });

    expect(result).toEqual({ ok: true, value: new Visit("V1", "2026-12-13") });
    expect(persistence.findAll()).toEqual([new Visit("V1", "2026-12-13")]);
  });

  it("deletes the requested visit", () => {
    const { persistence, service } = createService();
    service.create({ visitId: "V1", visitDate: "2026-12-12" });

    const result = service.delete("V1");

    expect(result).toEqual({ ok: true, value: new Visit("V1", "2026-12-12") });
    expect(persistence.findAll()).toEqual([]);
  });

  it("rejects all changes for an inactive Membership", () => {
    const { persistence, service } = createService(Membership.inactive());

    expect(service.create({ visitId: "V1", visitDate: "2026-12-12" }))
      .toMatchObject({ ok: false, code: "CONFLICT" });
    expect(service.update("V1", { visitDate: "2026-12-13" }))
      .toMatchObject({ ok: false, code: "CONFLICT" });
    expect(service.delete("V1")).toMatchObject({ ok: false, code: "CONFLICT" });
    expect(persistence.findAll()).toEqual([]);
  });
});
