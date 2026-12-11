package club;

import java.time.LocalDate;

public class Membership {
    private final String membershipId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String state;
    private final AccessControlSystem accessControlSystem;

    public Membership(String membershipId, LocalDate startDate, LocalDate endDate,
                      AccessControlSystem accessControlSystem) {
        this.membershipId = membershipId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.state = "Inactive";
        this.accessControlSystem = accessControlSystem;
    }

    public final boolean validate() {
        return membershipId != null && !membershipId.isEmpty()
                && startDate != null && endDate != null
                && !endDate.isBefore(startDate)
                && (state.equals("Active") || state.equals("Frozen"))
                && accessControlSystem != null;
    }

    public boolean activate() {
        if (startDate != null && endDate != null && !endDate.isBefore(startDate)) {
            state = "Active";
            return true;
        }
        return false;
    }

    public void freeze(LocalDate newStartDate, LocalDate newEndDate) {
        if (!state.equals("Active")) {
            System.out.println("Заморожування відхилено: абонемент не є активним.");
            return;
        }
        if (newStartDate == null || newEndDate == null
                || newEndDate.isBefore(newStartDate)) {
            System.out.println("Заморожування відхилено: некоректний період.");
            return;
        }
        startDate = newStartDate;
        endDate = newEndDate;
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
        if (state.equals("Frozen")) {
            state = "Active";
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
}
