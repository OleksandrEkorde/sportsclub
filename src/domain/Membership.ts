export class Membership {
  constructor(private readonly active: boolean) {}

  isActive(): boolean {
    return this.active;
  }

  static active(): Membership {
    return new Membership(true);
  }

  static inactive(): Membership {
    return new Membership(false);
  }
}
