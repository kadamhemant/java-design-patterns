package dp.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * BEFORE: the problem.
 *
 * Every user keeps direct references to every other user. With n users that is n*(n-1)
 * links to wire up, each user must know how to talk to all the others, and there is no
 * single place to enforce rules such as "muted users cannot talk".
 */
public class BeforeUser {

    private final String name;
    private final List<BeforeUser> contacts = new ArrayList<>();
    public final List<String> inbox = new ArrayList<>();

    public BeforeUser(String name) {
        this.name = name;
    }

    public void connectTo(BeforeUser other) {
        contacts.add(other);          // must be done in both directions, for every pair
    }

    public void send(String text) {
        for (BeforeUser contact : contacts) {
            contact.inbox.add(name + ": " + text);
        }
    }
}
