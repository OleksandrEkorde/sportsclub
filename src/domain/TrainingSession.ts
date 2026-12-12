import { Hall } from "./Hall.js";

export class TrainingSession {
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
    return this.capacity;
  }
}
