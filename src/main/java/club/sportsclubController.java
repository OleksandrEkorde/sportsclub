package club;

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
        return view.add(membership.addVisit(visitId, visitDate));
    }

    public sportsclubWebView.WebResponse update(String visitId, String visitDate) {
        return view.update(membership.updateVisit(visitId, visitDate));
    }

    public sportsclubWebView.WebResponse delete(String visitId) {
        return view.delete(membership.deleteVisit(visitId));
    }

}
