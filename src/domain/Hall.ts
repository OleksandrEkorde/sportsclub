export class Hall {
  constructor(
    public readonly hallId: string,
    public readonly capacity: number,
    public readonly openingTime: string,
    public readonly closingTime: string
  ) {}

  containsTime(time: string): boolean {
    return time >= this.openingTime && time <= this.closingTime;
  }

  isValid(): boolean {
    return this.capacity >= 0 && this.openingTime <= this.closingTime;
  }
}
