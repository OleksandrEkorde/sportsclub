package club;

public abstract class ClubParticipant {
    protected String participantId;
    protected String name;

    protected ClubParticipant(String participantId, String name) {
        this.participantId = participantId;
        this.name = name;
    }

    public String getParticipantId() {
        return participantId;
    }

    public String getName() {
        return name;
    }

    public abstract String getRole();
}
