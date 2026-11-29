package dp.creational.factorymethod;

/**
 * AFTER (Creator): declares the factory method and uses it.
 *
 * {@link #notifyUser} holds the shared workflow (validate, clean up, send) and calls
 * {@link #createNotifier()} to get the product. It never names a concrete notifier;
 * subclasses decide by overriding the factory method.
 */
public abstract class NotificationService {

    /** The factory method: subclasses return the notifier they need. */
    protected abstract Notifier createNotifier();

    public String notifyUser(String to, String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
        Notifier notifier = createNotifier();
        return notifier.send(to, message.strip());
    }
}
