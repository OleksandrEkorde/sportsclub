import { Membership } from "./Membership.js";

export class AccessControlSystem {
  constructor(private readonly membership: Membership) {}

  canChangeVisits(): boolean {
    return this.membership.isActive();
  }
}
