class SmartDocument {

    State state;
    User user;

    public SmartDocument(User user) {
        state = new Draft(this);
        this.user = user;
    }

    void render() {
        System.out.println("Rendering State...");
        state.render();
    }

    void publish() {
        System.out.println("Publishing State...");
        state.publish();
    }

    void reject() {
        System.out.println("Rejecting State...");
        state.reject();
    }

    void changeState(State newState) {
        System.out.println("Changing State from " + state.toString() + " to " + newState.toString());
        state = newState;
    }
}

abstract class State {

    SmartDocument document;

    State(SmartDocument doc) {
        document = doc;
    }

    public abstract void render();

    public abstract void publish();

    public abstract void reject();
}

class Draft extends State {

    public Draft(SmartDocument doc) {
        super(doc);
    }

    public void render() {
        System.out.println("Rendering Draft...");
    }

    public void publish() {
        System.out.println("Submitting Draft...");
        document.changeState(new Moderation(document));
    }

    public void reject() {
        System.out.println("Unable to reject Drafted Document.");
    }
}

class Moderation extends State {

    public Moderation(SmartDocument doc) {
        super(doc);
    }

    public void render() {
        System.out.println("Rendering Moderation...");
    }

    public void publish() {
        System.out.println("Approving Moderation...");
        document.changeState(new Published(document));
    }

    public void reject() {
        System.out.println("Rejecting Moderated Document...");
        if (!document.user.canReject()) {
            System.out.println("User role unable to reject Moderated Document.");
            return;
        }
        document.changeState(new Draft(document));
    }
}

class Published extends State {

    public Published(SmartDocument doc) {
        super(doc);
    }

    public void render() {
        System.out.println("Rendering Published...");
    }

    public void publish() {
        System.out.println("Already Published.");
    }

    public void reject() {
        System.out.println("Unable to reject Published Document.");
    }
}