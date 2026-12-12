import { describe, expect, it } from "vitest";
import { Visit } from "../../src/domain/Visit.js";

describe("Visit", () => {
  it("accepts required valid values", () => {
    expect(Visit.fromData({ visitId: "V1", visitDate: "2026-12-12" })).not.toBeNull();
  });

  it("rejects missing or invalid values", () => {
    expect(Visit.fromData({ visitId: "", visitDate: "2026-12-12" })).toBeNull();
    expect(Visit.fromData({ visitId: "V1", visitDate: "invalid" })).toBeNull();
  });
});
