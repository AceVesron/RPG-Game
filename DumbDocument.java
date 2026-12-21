public class DumbDocument {

    String state;
    User currentUser;

    public DumbDocument(User user) {
        currentUser = user;
        state = "draft";
    }

    String publish() {
        String out = "No state change";
        switch (state) {
            case "draft":
                state = "moderation";
                out = "State changed to moderation";
                break;
            case "moderation":
                if (currentUser.role == "admin") {
                    state = "published";
                    out = "State changed to moderation";
                }
                break;
            case "published":
                break;
        }

        return out;
    }

}

