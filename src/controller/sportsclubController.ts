import { VisitService } from "../domain/VisitService.js";

export class SportsclubController {
  constructor(private readonly visitService: VisitService) {}

  findAll() {
    return this.visitService.findAll();
  }

  create(body: unknown) {
    const data = typeof body === "object" && body !== null ? body as Record<string, unknown> : {};
    return this.visitService.create(data);
  }

  update(visitId: string, body: unknown) {
    const data = typeof body === "object" && body !== null ? body as Record<string, unknown> : {};
    return this.visitService.update(visitId, data);
  }

  delete(visitId: string) {
    return this.visitService.delete(visitId);
  }
}
