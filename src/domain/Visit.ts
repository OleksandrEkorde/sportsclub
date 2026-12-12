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
    const match = /^(\d{4})-(\d{2})-(\d{2})$/.exec(value);
    if (!match) return false;

    const year = Number(match[1]);
    const month = Number(match[2]);
    const day = Number(match[3]);
    if (month < 1 || month > 12 || day < 1) return false;

    const isLeapYear = year % 4 === 0 && (year % 100 !== 0 || year % 400 === 0);
    const daysInMonth = [31, isLeapYear ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31];
    return day <= daysInMonth[month - 1];
  }

  static fromData(data: Partial<VisitData>): Visit | null {
    if (!Visit.isValidVisitId(data.visitId) || !Visit.isValidVisitDate(data.visitDate)) {
      return null;
    }
    return new Visit(data.visitId.trim(), data.visitDate);
  }
}
