package club;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ClubMember extends ClubParticipant implements IClassSchedule {
    private final Set<Membership> memberships = new HashSet<Membership>();
    private final Set<Visit> visits = new HashSet<Visit>();
    private final Set<String> bookedSessionIds = new HashSet<String>();

    public ClubMember(String name, String participantId) {
        super(participantId, name);
    }

    public String getRole() {
        return "Член клубу";
    }

    public void purchaseMembership(Membership membership) {
        if (membership == null) {
            System.out.println("Придбання відхилено: абонемент не задано.");
            return;
        }
        if (membership.activate()) {
            AccessControlSystem accessControlSystem = membership.getAccessControlSystem();
            if (accessControlSystem == null || !accessControlSystem.checkAccess(this, membership)) {
                membership.cancel();
                System.out.println("Придбання відхилено: перевірка доступу не пройдено.");
                return;
            }
            memberships.add(membership);
            System.out.println("Абонемент придбано. Стан: Активний.");
            return;
        }
        System.out.println("Придбання абонемента відхилено.");
    }

    public void freezeMembership(Membership membership) {
        if (membership == null) {
            System.out.println("Заморожування відхилено: абонемент не знайдено.");
            return;
        }
        membership.freeze(LocalDate.now(), LocalDate.now().plusDays(30));
    }

    public boolean bookSession(TrainingSession session) {
        if (session == null) {
            System.out.println("Бронювання відхилено: заняття не задано.");
            return false;
        }
        boolean hasActiveMembership = false;
        for (Membership membership : memberships) {
            if (membership.isActive()) {
                hasActiveMembership = true;
                break;
            }
        }
        if (!hasActiveMembership) {
            System.out.println("Бронювання відхилено: активний абонемент відсутній.");
            return false;
        }
        if (bookedSessionIds.contains(session.getSessionId())) {
            System.out.println("Бронювання відхилено: це заняття вже заброновано.");
            return false;
        }
        if (!session.reserveSeatIfAvailable()) {
            System.out.println("Бронювання відхилено: вільних місць немає.");
            return false;
        }
        bookedSessionIds.add(session.getSessionId());
        Visit visit = new Visit("visit-" + session.getSessionId(),
                LocalDate.now(), session, this);
        visits.add(visit);
        for (Membership membership : memberships) {
            if (membership.isActive()) {
                try {
                    membership.saveVisit(visit);
                } catch (RuntimeException exception) {
                    System.out.println("Помилка збереження відвідування: "
                            + exception.getMessage());
                }
            }
        }
        System.out.println("Бронювання успішне: " + session.getSessionId()
                + ". Вільних місць: " + session.getAvailableSeats() + ".");
        return true;
    }

    public String viewSchedule() {
        return "Розклад доступний члену клубу";
    }

    public void updateSchedule(TrainingSession session) {
        if (session != null) {
            System.out.println("Член клубу отримав оновлення розкладу: "
                    + session.getSessionId());
        }
    }

}
