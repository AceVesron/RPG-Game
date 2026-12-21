class User {
    public String role;

    public User(String role) {
        this.role = role;
    }

    public boolean canReject() {
        if ("admin".equals(role) ||
                "moderator".equals(role) ||
                "supervisor".equals(role) ||
                "editor".equals(role) ||
                "reviewer".equals(role))
            return true;
        return false;
    }
}