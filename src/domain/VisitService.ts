import { Visit } from "./Visit.js";
import { failure, success, OperationResult } from "./OperationResult.js";
import { AccessControlSystem } from "./AccessControlSystem.js";
import { VisitPersistenceService } from "../persistence/VisitPersistenceService.js";

export class VisitService {
  constructor(
    private readonly persistence: VisitPersistenceService,
    private readonly accessControl: AccessControlSystem
  ) {}

  findAll(): Visit[] {
    return this.persistence.findAll();
  }

  create(data: Partial<{ visitId: unknown; visitDate: unknown }>): OperationResult<Visit> {
    if (typeof data.visitId !== "string" || data.visitId.trim().length === 0
      || typeof data.visitDate !== "string" || data.visitDate.trim().length === 0) {
      return failure("INVALID", "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
    }
    if (!Visit.isValidVisitDate(data.visitDate)) {
      return failure("INVALID", "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
    }
    if (!this.accessControl.canChangeVisits()) {
      return failure("CONFLICT", "Зміну відвідувань заборонено: абонемент не активний.");
    }
    const visit = new Visit(data.visitId.trim(), data.visitDate);
    if (this.persistence.findById(visit.visitId)) {
      return failure("INVALID", "Дані не пройшли перевірку: visitId не може повторюватися.");
    }
    if (!this.persistence.save(visit)) {
      return failure("CONFLICT", "Зміну відвідувань тимчасово заборонено.");
    }
    return success(visit);
  }

  update(visitId: string, data: Partial<{ visitDate: unknown }>): OperationResult<Visit> {
    if (typeof data.visitDate !== "string" || data.visitDate.trim().length === 0) {
      return failure("INVALID", "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
    }
    if (!Visit.isValidVisitDate(data.visitDate)) {
      return failure("INVALID", "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
    }
    if (!this.accessControl.canChangeVisits()) {
      return failure("CONFLICT", "Зміну відвідувань заборонено: абонемент не активний.");
    }
    if (!Visit.isValidVisitId(visitId)) return failure("INVALID", "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
    const existing = this.persistence.findById(visitId);
    if (!existing) return failure("NOT_FOUND", "Об'єкт не знайдено.");
    if (!this.persistence.update(visitId, data.visitDate)) return failure("NOT_FOUND", "Об'єкт не знайдено.");
    return success(new Visit(visitId, data.visitDate));
  }

  delete(visitId: string): OperationResult<Visit> {
    if (!this.accessControl.canChangeVisits()) {
      return failure("CONFLICT", "Зміну відвідувань заборонено: абонемент не активний.");
    }
    if (!Visit.isValidVisitId(visitId)) {
      return failure("INVALID", "Дані не пройшли перевірку: visitId є обов'язковим.");
    }
    const existing = this.persistence.findById(visitId);
    if (!existing) return failure("NOT_FOUND", "Об'єкт не знайдено.");
    if (!this.persistence.delete(visitId)) return failure("NOT_FOUND", "Об'єкт не знайдено.");
    return success(existing);
  }
}
