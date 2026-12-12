import { ClubParticipant } from "./ClubParticipant.js";
import { TrainingSession } from "./TrainingSession.js";

export class Instructor extends ClubParticipant {
  createSession(session: TrainingSession): TrainingSession | null {
    return session.isValid() ? session : null;
  }
}
