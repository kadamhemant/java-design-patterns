package dp.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * AFTER: a Colleague.
 *
 * A user knows only the mediator. To talk to anyone it asks the mediator, so users are
 * decoupled from each other and can be added or removed freely.
 */
public class User {

    private final String name;
    private final ChatMediator mediator;
    private final List<String> inbox = new ArrayList<>();

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
        mediator.register(this);
    }

    public String name() {
        return name;
    }

    public void say(String text) {
        mediator.broadcast(this, text);
    }

    public void whisper(String toName, String text) {
        mediator.direct(this, toName, text);
    }

    void receive(String from, String text) {
        inbox.add(from + ": " + text);
    }

    public List<String> inbox() {
        return inbox;
    }
}
