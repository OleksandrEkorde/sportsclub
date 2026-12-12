import { ClubParticipant } from "./ClubParticipant.js";
import { Membership } from "./Membership.js";

export class ClubMember extends ClubParticipant {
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
}
