package dp.behavioral.strategy;

/**
 * AFTER: the Strategy interface.
 *
 * Every payment algorithm hides behind this one method. It has a single abstract method,
 * so it is also usable as a lambda target (see {@link LambdaStrategies}).
 */
public interface PaymentStrategy {

    /** Pays the given amount in whole dollars and returns a receipt line. */
    String pay(int amount);
}
