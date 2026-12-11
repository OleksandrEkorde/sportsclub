package club;

public class Administrator extends ClubParticipant implements IClassSchedule {
    private TrainingSession viewedSession;

    public Administrator(String name, String participantId) {
        super(participantId, name);
    }

    public String getRole() {
        return "Адміністратор";
    }

    public String viewSchedule() {
        return viewedSession == null ? "Розклад порожній"
                : "Заняття " + viewedSession.getSessionId();
    }

    public void updateSchedule(TrainingSession session) {
        viewedSession = session;
    }

    public void viewHallOccupancy(Hall hall) {
        if (hall == null) {
            System.out.println("Заповненість відхилено: зал не задано.");
            return;
        }
        if (hall.getSessions().isEmpty()) {
            System.out.println("У залі " + hall.getName()
                    + " немає запланованих занять. Вільних місць: "
                    + hall.getAvailableSeats() + ".");
            return;
        }
        System.out.println("Заповненість зали " + hall.getName() + ": "
                + hall.getOccupancy() + "/" + hall.getMaxCapacity()
                + ", вільно " + hall.getAvailableSeats() + ".");
    }
}
