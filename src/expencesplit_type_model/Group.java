package expencesplit_type_model;

import java.util.List;

public class Group {
    private String groupId;
    private String groupName;
    private List<User> users;

    public Group(String groupId, String groupName, List<User> users) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.users = users;
    }

    public List<User> getUsers() {
        return users;
    }
}
