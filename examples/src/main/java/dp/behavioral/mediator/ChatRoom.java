package dp.behavioral.mediator;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * AFTER: the Concrete Mediator.
 *
 * Holds the whole conversation logic in one place: who receives what, and the "muted"
 * rule. n users need only n links (user to room) instead of n*(n-1).
 */
public class ChatRoom implements ChatMediator {

    private final Map<String, User> users = new LinkedHashMap<>();
    private final Set<String> muted = new HashSet<>();

    @Override
    public void register(User user) {
        users.put(user.name(), user);
    }

    public void mute(String name) {
        muted.add(name);
    }

    @Override
    public void broadcast(User from, String text) {
        if (muted.contains(from.name())) {
            return;                                   // rule enforced centrally
        }
        for (User user : users.values()) {
            if (user != from) {
                user.receive(from.name(), text);
            }
        }
    }

    @Override
    public void direct(User from, String toName, String text) {
        User target = users.get(toName);
        if (target != null && !muted.contains(from.name())) {
            target.receive(from.name() + " (private)", text);
        }
    }
}
