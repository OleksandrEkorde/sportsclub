package club;

import java.time.LocalDate;

public class Visit {
    private final String visitId;
    private final LocalDate visitDate;
    private final TrainingSession session;
    private final ClubMember member;

    public Visit(String visitId, LocalDate visitDate,
                 TrainingSession session, ClubMember member) {
        this.visitId = visitId;
        this.visitDate = visitDate;
        this.session = session;
        this.member = member;
    }

    public String getVisitId() {
        return visitId;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public TrainingSession getSession() {
        return session;
    }

    public ClubMember getMember() {
        return member;
    }
}
