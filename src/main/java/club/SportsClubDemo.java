package club;

import club.persistence.PersistenceModule;
import club.persistence.VisitHtmlReportGenerator;
import club.persistence.VisitPersistenceService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SportsClubDemo {
    public static void main(String[] args) {
        System.out.println("=== Імітаційний прототип спортивного клубу ===");

        Injector injector = Guice.createInjector(new PersistenceModule());
        AccessControlSystem accessControl = new AccessControlSystem();
        ClubMember member = new ClubMember("Олена Петренко", "M-001");
        Membership membership = createMembership(injector,
                "MS-001", LocalDate.now(), LocalDate.now().plusMonths(3),
                accessControl);

        member.purchaseMembership(membership);
        System.out.println("Перевірка доступу: "
                + (accessControl.checkAccess(member, membership)
                        ? "дозволено" : "відхилено"));

        LocalDateTime opening = LocalDateTime.now().plusDays(1).withHour(8).withMinute(0).withSecond(0).withNano(0);
        Hall hall = new Hall("H-001", "Основний зал", 5);
        LocalDateTime start = opening.withHour(18);
        LocalDateTime end = start.plusHours(1);

        TrainingSession session = new TrainingSession(
                "T-001", start, end, 2, hall);
        Instructor instructor = new Instructor("Іван Коваль", "I-001");
        instructor.createSession(session);

        member.bookSession(session);
        member.bookSession(session);

        TrainingSession fullSession = new TrainingSession(
                "T-002", start.plusHours(2), end.plusHours(2), 1, hall);
        instructor.createSession(fullSession);
        ClubMember anotherMember = new ClubMember("Андрій Іваненко", "M-002");
        Membership anotherMembership = createMembership(injector,
                "MS-002", LocalDate.now(), LocalDate.now().plusMonths(3),
                accessControl);
        anotherMember.purchaseMembership(anotherMembership);
        anotherMember.bookSession(fullSession);
        member.bookSession(fullSession);

        Administrator administrator = new Administrator("Марія Шевченко", "A-001");
        administrator.viewHallOccupancy(hall);

        member.freezeMembership(membership);
        System.out.println("Стан абонемента після заморожування: "
                + "Заморожений");
        membership.freeze(LocalDate.now(), LocalDate.now().plusDays(30));
        System.out.println("Повторне заморожування: стан залишився "
                + "Заморожений");
        membership.reactivate();
        System.out.println("Стан абонемента після поновлення: "
                + (membership.getState().equals("Active")
                        ? "Активний" : "Заморожений"));

        Membership completedFreeze = createMembership(injector,
                "MS-004", LocalDate.now(), LocalDate.now().plusMonths(3),
                accessControl);
        ClubMember freezeMember = new ClubMember("Олег Кравченко", "M-004");
        freezeMember.purchaseMembership(completedFreeze);
        completedFreeze.freeze(LocalDate.now().minusDays(30),
                LocalDate.now().minusDays(1));
        completedFreeze.reactivate();
        System.out.println("Стан після завершеного періоду заморожування: "
                + "Активний");

        Membership expiredMembership = createMembership(injector,
                "MS-003", LocalDate.now().minusMonths(2),
                LocalDate.now().minusMonths(1), accessControl);
        ClubMember expiredMember = new ClubMember("Світлана Бойко", "M-003");
        expiredMember.purchaseMembership(expiredMembership);
        expiredMember.bookSession(session);
        System.out.println("Стан простроченого абонемента: "
                + "Прострочений");

        try {
            VisitPersistenceService persistenceService =
                    injector.getInstance(VisitPersistenceService.class);
            new VisitHtmlReportGenerator().generate(persistenceService.findAll());
        } catch (Exception exception) {
            System.out.println("Помилка формування SQLite або HTML-виводу: "
                    + exception.getMessage());
        }

        System.out.println("Демонстрація завершена.");
    }

    private static Membership createMembership(Injector injector, String membershipId,
                                                LocalDate startDate, LocalDate endDate,
                                                AccessControlSystem accessControl) {
        Membership membership = injector.getInstance(Membership.class);
        membership.initialize(membershipId, startDate, endDate, accessControl);
        return membership;
    }
}
