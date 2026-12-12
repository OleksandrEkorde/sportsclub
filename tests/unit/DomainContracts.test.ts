import { describe, expect, it } from "vitest";
import { Membership } from "../../src/domain/Membership.js";
import { AccessControlSystem } from "../../src/domain/AccessControlSystem.js";
import { Hall } from "../../src/domain/Hall.js";
import { TrainingSession } from "../../src/domain/TrainingSession.js";
import { ClubMember } from "../../src/domain/ClubMember.js";

describe("Domain contracts", () => {
  it("allows access only for active membership", () => {
    expect(new AccessControlSystem(Membership.active()).canChangeVisits()).toBe(true);
    expect(new AccessControlSystem(Membership.inactive()).canChangeVisits()).toBe(false);
  });

  it("supports schedule updates and duplicate/occupied booking refusal", () => {
    const hall = new Hall("H1", 1, "09:00", "21:00");
    const session = new TrainingSession("S1", "10:00", "11:00", 1, hall);
    const member = new ClubMember("P1", "Member", Membership.active());

    expect(member.viewSchedule()).toBe("Розклад доступний члену клубу");
    expect(member.updateSchedule(session)).toBe(true);
    expect(member.bookSession(session)).toBe(true);
    expect(member.bookSession(session)).toBe(false);
    expect(session.availablePlaces()).toBe(0);
    expect(member.findAll()).toEqual([session]);
  });
});
