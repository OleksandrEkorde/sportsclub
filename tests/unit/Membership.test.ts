import { describe, expect, it } from "vitest";
import { Membership } from "../../src/domain/Membership.js";

describe("Membership", () => {
  it("distinguishes active and inactive membership", () => {
    expect(Membership.active().isActive()).toBe(true);
    expect(Membership.inactive().isActive()).toBe(false);
  });
});
