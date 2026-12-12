import { ClubParticipant } from "./ClubParticipant.js";
import { Membership } from "./Membership.js";
import { TrainingSession } from "./TrainingSession.js";
import { IClassSchedule } from "./IClassSchedule.js";

export class ClubMember extends ClubParticipant implements IClassSchedule {
  private readonly sessions = new Map<string, TrainingSession>();
  private readonly bookedSessionIds = new Set<string>();

  constructor(participantId: string, name: string, private membership: Membership) {
    super(participantId, name);
  }

  purchaseMembership(membership: Membership): void {
    this.membership = membership;
  }

  freezeMembership(): void {
    this.membership = Membership.inactive();
  }

  isMembershipActive(): boolean {
    return this.membership.isActive();
  }

  viewSchedule(): string {
    return "Розклад доступний члену клубу";
  }

  updateSchedule(session: TrainingSession): boolean {
    if (!session.isValid()) {
      return false;
    }
    this.sessions.set(session.sessionId, session);
    return true;
  }

  findAll(): TrainingSession[] {
    return Array.from(this.sessions.values());
  }

  bookSession(session: TrainingSession | null): boolean {
    if (!session || !session.isValid()) {
      return false;
    }
    if (!this.membership.isActive()) {
      return false;
    }
    if (this.bookedSessionIds.has(session.sessionId)) {
      return false;
    }
    if (!session.reserveSeatIfAvailable()) {
      return false;
    }
    this.bookedSessionIds.add(session.sessionId);
    this.sessions.set(session.sessionId, session);
    return true;
  }
}
