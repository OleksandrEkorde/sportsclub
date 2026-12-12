export class Hall {
  private occupancy = 0;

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

  registerOccupancy(count: number): boolean {
    if (count < 0 || this.occupancy + count > this.capacity) {
      return false;
    }
    this.occupancy += count;
    return true;
  }

  getAvailablePlaces(): number {
    return Math.max(0, this.capacity - this.occupancy);
  }
}
