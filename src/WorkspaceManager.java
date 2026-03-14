import java.util.ArrayList;
import java.util.List;

public class WorkspaceManager {
    private List<Member> members = new ArrayList<>();
    private Member currentUser;

    public void registerMember(String name, int age, String idStr, String pin) {
        int id = Integer.parseInt(idStr);
        members.add(new Member(id, name, age, pin));
    }

    public boolean login(String idStr, String pin) {
        for (Member m : members) {
            if (String.valueOf(m.getMemberId()).equals(idStr) && m.getPin().equals(pin)) {
                currentUser = m;
                return true;
            }
        }
        return false;
    }

    public boolean isMemberExists(String idStr) {
        for (Member m : members) {
            if (String.valueOf(m.getMemberId()).equals(idStr)) return true;
        }
        return false;
    }

    public Member getCurrentUser() { return currentUser; }
}