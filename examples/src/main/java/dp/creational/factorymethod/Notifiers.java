package dp.creational.factorymethod;

import java.util.Map;
import java.util.function.Supplier;

/**
 * Modern Java twist: static factory methods plus constructor references.
 *
 * Because {@link Notifier} has one method, a new channel can be a lambda, and the
 * "which class?" decision becomes a lookup table of {@code Supplier}s instead of a
 * subclass per channel. Subclassing is still the classic form; this is the light one.
 */
public final class Notifiers {

    private static final Map<String, Supplier<Notifier>> CHANNELS = Map.of(
            "email", EmailNotifier::new,
            "sms", SmsNotifier::new,
            "push", () -> (to, message) -> "PUSH to " + to + " | " + message);

    private Notifiers() {}

    /** A static factory method: callers get a Notifier without knowing the class. */
    public static Notifier create(String channel) {
        Supplier<Notifier> supplier = CHANNELS.get(channel);
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown channel: " + channel);
        }
        return supplier.get();
    }
}
