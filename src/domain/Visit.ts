export type VisitData = {
  visitId: string;
  visitDate: string;
};

export class Visit {
  constructor(
    public readonly visitId: string,
    public readonly visitDate: string
  ) {}

  static isValidVisitId(value: unknown): value is string {
    return typeof value === "string" && value.trim().length > 0;
  }

  static isValidVisitDate(value: unknown): value is string {
    if (typeof value !== "string" || value.trim().length === 0) return false;
    const date = new Date(value);
    return !Number.isNaN(date.getTime()) && /^\d{4}-\d{2}-\d{2}$/.test(value);
  }

  static fromData(data: Partial<VisitData>): Visit | null {
    if (!Visit.isValidVisitId(data.visitId) || !Visit.isValidVisitDate(data.visitDate)) {
      return null;
    }
    return new Visit(data.visitId.trim(), data.visitDate);
  }
}
