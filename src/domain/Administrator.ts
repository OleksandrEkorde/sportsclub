import { ClubParticipant } from "./ClubParticipant.js";
import { TrainingSession } from "./TrainingSession.js";

export class Administrator extends ClubParticipant {
  getAvailablePlaces(session: TrainingSession): number {
    return session.availablePlaces();
  }
}
