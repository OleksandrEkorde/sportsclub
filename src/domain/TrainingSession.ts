import { Hall } from "./Hall.js";

export class TrainingSession {
  private reservedSeats = 0;

  constructor(
    public readonly sessionId: string,
    public readonly startTime: string,
    public readonly endTime: string,
    public readonly capacity: number,
    public readonly hall: Hall
  ) {}

  isValid(): boolean {
    return this.startTime < this.endTime
      && this.hall.isValid()
      && this.hall.containsTime(this.startTime)
      && this.hall.containsTime(this.endTime)
      && this.capacity >= 0
      && this.capacity <= this.hall.capacity;
  }

  availablePlaces(): number {
    return Math.max(0, this.capacity - this.reservedSeats);
  }

  reserveSeatIfAvailable(): boolean {
    if (this.reservedSeats >= this.capacity) {
      return false;
    }
    if (!this.hall.registerOccupancy(1)) {
      return false;
    }
    this.reservedSeats++;
    return true;
  }
}
