package club;

public class AccessControlSystem {
    public boolean checkAccess(ClubMember member, Membership membership) {
        return member != null && membership != null && membership.validate();
    }

    public boolean grantAccess(Visit visit) {
        return visit != null && visit.getMember() != null && visit.getSession() != null;
    }
}
