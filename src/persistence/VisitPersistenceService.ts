import { Visit } from "../domain/Visit.js";

export interface VisitPersistenceService {
  findAll(): Visit[];
  findById(visitId: string): Visit | null;
  save(visit: Visit): boolean;
  update(visitId: string, visitDate: string): boolean;
  delete(visitId: string): boolean;
}
