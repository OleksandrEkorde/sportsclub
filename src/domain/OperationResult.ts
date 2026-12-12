export type OperationErrorCode = "INVALID" | "NOT_FOUND" | "CONFLICT";

export type OperationResult<T> =
  | { ok: true; value: T }
  | { ok: false; code: OperationErrorCode; message: string };

export function success<T>(value: T): OperationResult<T> {
  return { ok: true, value };
}

export function failure<T>(code: OperationErrorCode, message: string): OperationResult<T> {
  return { ok: false, code, message };
}
