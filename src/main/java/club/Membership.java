package club;

import club.persistence.VisitPersistenceService;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Membership {
    private String membershipId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String state;
    private LocalDate frozenUntil;
    private AccessControlSystem accessControlSystem;
    private final VisitPersistenceService visitPersistenceService;
    private final List<Visit> visits = new ArrayList<>();

    public enum OperationFailure {
        NONE,
        INVALID_DATA,
        NOT_FOUND,
        CHANGE_FORBIDDEN
    }

    public record OperationResult(
            boolean success,
            String message,
            OperationFailure failure,
            List<Visit> visits) {
        public static OperationResult success(String message, List<Visit> visits) {
            return new OperationResult(true, message, OperationFailure.NONE, visits);
        }

        public static OperationResult failure(OperationFailure failure, String message) {
            return new OperationResult(false, message, failure, List.of());
        }
    }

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

    public OperationResult readVisits() {
        synchronizeVisits();
        return OperationResult.success("Дані прочитано.", List.copyOf(visits));
    }

    public OperationResult addVisit(String visitId, String visitDate) {
        if (visitId == null || visitId.isBlank() || visitDate == null || visitDate.isBlank()) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
        }

        LocalDate date;
        try {
            date = LocalDate.parse(visitDate);
        } catch (DateTimeParseException exception) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
        }
        return addVisit(new Visit(visitId, date, null, null));
    }

    public OperationResult addVisit(Visit visit) {
        if (!isActive()) {
            return OperationResult.failure(
                    OperationFailure.CHANGE_FORBIDDEN,
                    "Зміну відвідувань заборонено: абонемент не активний.");
        }
        if (visit == null || visit.getVisitId() == null
                || visit.getVisitId().isBlank()
                || visit.getVisitDate() == null) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
        }
        if (visitPersistenceService == null) {
            return OperationResult.failure(
                    OperationFailure.CHANGE_FORBIDDEN,
                    "Зміну відвідувань тимчасово заборонено.");
        }
        if (visitPersistenceService.findById(visit.getVisitId()) != null) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId не може повторюватися.");
        }
        try {
            visitPersistenceService.save(visit);
            synchronizeVisits();
            return OperationResult.success("Відвідування успішно додано.", List.copyOf(visits));
        } catch (RuntimeException exception) {
            return OperationResult.failure(
                    OperationFailure.CHANGE_FORBIDDEN,
                    "Зміну відвідувань тимчасово заборонено.");
        }
    }

    public OperationResult updateVisit(String visitId, LocalDate visitDate) {
        if (!isActive()) {
            return OperationResult.failure(
                    OperationFailure.CHANGE_FORBIDDEN,
                    "Зміну відвідувань заборонено: абонемент не активний.");
        }
        if (visitId == null || visitId.isBlank() || visitDate == null) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
        }
        if (visitPersistenceService == null
                || visitPersistenceService.findById(visitId) == null) {
            return OperationResult.failure(
                    OperationFailure.NOT_FOUND,
                    "Об'єкт не знайдено.");
        }
        Visit updated = new Visit(visitId, visitDate, null, null);
        if (!visitPersistenceService.update(visitId, updated)) {
            return OperationResult.failure(
                    OperationFailure.NOT_FOUND,
                    "Об'єкт не знайдено.");
        }
        synchronizeVisits();
        return OperationResult.success("Відвідування успішно виправлено.", List.copyOf(visits));
    }

    public OperationResult updateVisit(String visitId, String visitDate) {
        if (visitId == null || visitId.isBlank() || visitDate == null || visitDate.isBlank()) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId і visitDate є обов'язковими.");
        }

        LocalDate date;
        try {
            date = LocalDate.parse(visitDate);
        } catch (DateTimeParseException exception) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
        }
        return updateVisit(visitId, date);
    }

    public OperationResult deleteVisit(String visitId) {
        if (!isActive()) {
            return OperationResult.failure(
                    OperationFailure.CHANGE_FORBIDDEN,
                    "Зміну відвідувань заборонено: абонемент не активний.");
        }
        if (visitId == null || visitId.isBlank()) {
            return OperationResult.failure(
                    OperationFailure.INVALID_DATA,
                    "Дані не пройшли перевірку: visitId є обов'язковим.");
        }
        if (visitPersistenceService == null
                || visitPersistenceService.findById(visitId) == null) {
            return OperationResult.failure(
                    OperationFailure.NOT_FOUND,
                    "Об'єкт не знайдено.");
        }
        if (!visitPersistenceService.delete(visitId)) {
            return OperationResult.failure(
                    OperationFailure.NOT_FOUND,
                    "Об'єкт не знайдено.");
        }
        synchronizeVisits();
        return OperationResult.success("Відвідування успішно видалено.", List.copyOf(visits));
    }

    private void synchronizeVisits() {
        visits.clear();
        if (visitPersistenceService != null) {
            visits.addAll(visitPersistenceService.findAll());
        }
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
