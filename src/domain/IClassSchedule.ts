import { TrainingSession } from "./TrainingSession.js";

export interface IClassSchedule {
  findAll(): TrainingSession[];
  update(session: TrainingSession): boolean;
}
