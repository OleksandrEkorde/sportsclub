import { Visit } from "../domain/Visit.js";
import { OperationResult } from "../domain/OperationResult.js";

export type HttpResult = { status: number; body: unknown };

export class SportsclubWebView {
  successVisits(visits: Visit[]): HttpResult {
    return { status: 200, body: visits };
  }

  successCreated(visit: Visit): HttpResult {
    return { status: 201, body: { message: "Відвідування успішно додано." } };
  }

  successUpdated(visit: Visit): HttpResult {
    return { status: 200, body: { message: "Відвідування успішно виправлено." } };
  }

  successDeleted(): HttpResult {
    return { status: 200, body: { message: "Відвідування успішно видалено." } };
  }

  operationResult(result: OperationResult<Visit>): HttpResult {
    if (result.ok) return this.successUpdated(result.value);
    if (result.code === "INVALID") return { status: 400, body: { message: result.message } };
    if (result.code === "NOT_FOUND") return { status: 404, body: { message: result.message } };
    return { status: 409, body: { message: result.message } };
  }
}
