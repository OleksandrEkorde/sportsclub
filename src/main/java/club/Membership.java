package club;

import club.persistence.VisitPersistenceService;
import jakarta.inject.Inject;
import java.time.LocalDate;

public class Membership {
    private String membershipId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String state;
    private LocalDate frozenUntil;
    private AccessControlSystem accessControlSystem;
    private final VisitPersistenceService visitPersistenceService;

    @Inject
    public Membership(VisitPersistenceService visitPersistenceService) {
        this.visitPersistenceService = visitPersistenceService;
        this.membershipId = "";
        this.startDate = LocalDate.now();
        this.endDate = LocalDate.now();
        this.state = "Inactive";
        this.accessControlSystem = new AccessControlSystem();
    }

    public Membership(String membershipId, LocalDate startDate, LocalDate endDate,
                      AccessControlSystem accessControlSystem) {
        this(membershipId, startDate, endDate, accessControlSystem, null);
    }

    public Membership(String membershipId, LocalDate startDate, LocalDate endDate,
                      AccessControlSystem accessControlSystem,
                      VisitPersistenceService visitPersistenceService) {
        this.membershipId = membershipId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.state = "Inactive";
        this.accessControlSystem = accessControlSystem;
        this.visitPersistenceService = visitPersistenceService;
    }

    public void initialize(String membershipId, LocalDate startDate, LocalDate endDate,
                           AccessControlSystem accessControlSystem) {
        this.membershipId = membershipId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.state = "Inactive";
        this.frozenUntil = null;
        this.accessControlSystem = accessControlSystem;
    }

    public void saveVisit(Visit visit) {
        if (visitPersistenceService == null) {
            return;
        }
        visitPersistenceService.save(visit);
    }

    public final boolean validate() {
        refreshExpiredState(LocalDate.now());
        return membershipId != null && !membershipId.isEmpty()
                && startDate != null && endDate != null
                && !endDate.isBefore(startDate)
                && state.equals("Active")
                && accessControlSystem != null;
    }

    public boolean activate() {
        refreshExpiredState(LocalDate.now());
        if (!state.equals("Inactive")) {
            return false;
        }
        if (startDate != null && endDate != null && !endDate.isBefore(startDate)) {
            if (endDate.isBefore(LocalDate.now())) {
                state = "Expired";
                return false;
            }
            state = "Active";
            return true;
        }
        return false;
    }

    public boolean isActive() {
        refreshExpiredState(LocalDate.now());
        return "Active".equals(state);
    }

    private void refreshExpiredState(LocalDate today) {
        if (endDate != null && endDate.isBefore(today)
                && ("Active".equals(state) || "Frozen".equals(state))) {
            state = "Expired";
        }
    }

    public void freeze(LocalDate newStartDate, LocalDate newEndDate) {
        refreshExpiredState(LocalDate.now());
        if (!state.equals("Active")) {
            System.out.println("Заморожування відхилено: абонемент не є активним.");
            return;
        }
        if (newStartDate == null || newEndDate == null
                || newEndDate.isBefore(newStartDate)) {
            System.out.println("Заморожування відхилено: некоректний період.");
            return;
        }
        frozenUntil = newEndDate;
        state = "Frozen";
    }

    public void freeze(int days) {
        if (days <= 0) {
            System.out.println("Заморожування відхилено: кількість днів має бути додатною.");
            return;
        }
        freeze(LocalDate.now(), LocalDate.now().plusDays(days));
    }

    public void reactivate() {
        refreshExpiredState(LocalDate.now());
        if (state.equals("Frozen")) {
            if (frozenUntil != null && frozenUntil.isAfter(LocalDate.now())) {
                System.out.println("Поновлення відхилено: період заморожування ще триває.");
                return;
            }
            state = "Active";
            frozenUntil = null;
            return;
        }
        System.out.println("Поновлення відхилено: абонемент не заморожено.");
    }

    public void cancel() {
        state = "Cancelled";
    }

    public void expire() {
        state = "Expired";
    }

    public String getState() {
        refreshExpiredState(LocalDate.now());
        return state;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public AccessControlSystem getAccessControlSystem() {
        return accessControlSystem;
    }

    public String getMembershipId() {
        return membershipId;
    }
}
