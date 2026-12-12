import { describe, expect, it } from "vitest";
import { ClubMember } from "../../src/domain/ClubMember.js";
import { Membership } from "../../src/domain/Membership.js";
import { Instructor } from "../../src/domain/Instructor.js";
import { Administrator } from "../../src/domain/Administrator.js";
import { Hall } from "../../src/domain/Hall.js";
import { TrainingSession } from "../../src/domain/TrainingSession.js";

describe("Migrated domain classes", () => {
  it("preserves membership, instructor, hall and administrator behavior", () => {
    const member = new ClubMember("P1", "Member", Membership.active());
    member.freezeMembership();
    expect(member.isMembershipActive()).toBe(false);

    const hall = new Hall("H1", 20, "09:00", "21:00");
    const validSession = new TrainingSession("S1", "10:00", "11:00", 20, hall);
    const instructor = new Instructor("I1", "Instructor");
    expect(instructor.createSession(validSession)).not.toBeNull();

    const administrator = new Administrator("A1", "Administrator");
    expect(administrator.getAvailablePlaces(validSession)).toBe(20);
  });
});
