package club;

public class Instructor extends ClubParticipant implements IClassSchedule {
    private TrainingSession lastSession;

    public Instructor(String name, String participantId) {
        super(participantId, name);
    }

    public String getRole() {
        return "Інструктор";
    }

    public void createSession(TrainingSession session) {
        if (session == null || !session.validate()) {
            System.out.println("Створення заняття відхилено: некоректні дані.");
            return;
        }
        updateSchedule(session);
    }

    public String viewSchedule() {
        return lastSession == null ? "Розклад порожній"
                : "Заняття " + lastSession.getSessionId();
    }

    public void updateSchedule(TrainingSession session) {
        if (session == null) {
            return;
        }
        lastSession = session;
        session.getHall().addSession(session);
        System.out.println("Заняття " + session.getSessionId()
                + " додано до розкладу.");
    }
}
