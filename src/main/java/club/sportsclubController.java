package club;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class sportsclubController {
    private final Membership membership;
    private final sportsclubWebView view;

    public sportsclubController(Membership membership, sportsclubWebView view) {
        this.membership = membership;
        this.view = view;
    }

    public sportsclubWebView.WebResponse read() {
        return view.read(membership.readVisits());
    }

    public sportsclubWebView.WebResponse add(String visitId, String visitDate) {
        LocalDate date;
        try {
            date = parseDate(visitDate);
        } catch (DateTimeParseException exception) {
            return view.validationFailure(
                    "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
        }
        return view.add(membership.addVisit(new Visit(visitId, date, null, null)));
    }

    public sportsclubWebView.WebResponse update(String visitId, String visitDate) {
        LocalDate date;
        try {
            date = parseDate(visitDate);
        } catch (DateTimeParseException exception) {
            return view.validationFailure(
                    "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD.");
        }
        return view.update(membership.updateVisit(visitId, date));
    }

    public sportsclubWebView.WebResponse delete(String visitId) {
        return view.delete(membership.deleteVisit(visitId));
    }

    private LocalDate parseDate(String visitDate) {
        if (visitDate == null || visitDate.isBlank()) {
            throw new DateTimeParseException("Порожня дата", "", 0);
        }
        return LocalDate.parse(visitDate);
    }
}
