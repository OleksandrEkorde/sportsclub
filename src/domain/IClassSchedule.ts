import { TrainingSession } from "./TrainingSession.js";

export interface IClassSchedule {
  viewSchedule(): string;
  updateSchedule(session: TrainingSession): boolean;
  findAll(): TrainingSession[];
}
