package dp.creational.factorymethod;

/**
 * AFTER (Product): the common interface of everything the factory method can create.
 *
 * The client code only ever talks to this interface, never to a concrete channel.
 * It has a single method, so a lambda can implement it (see {@code Notifiers}).
 */
public interface Notifier {

    /** Delivers the message and returns a short receipt describing what was sent. */
    String send(String to, String message);
}
