package dp.behavioral.mediator;

/** AFTER: the Mediator interface. Colleagues talk to it, never to each other. */
public interface ChatMediator {

    void register(User user);

    void broadcast(User from, String text);

    void direct(User from, String toName, String text);
}
