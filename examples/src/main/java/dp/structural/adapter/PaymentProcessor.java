package dp.structural.adapter;

/**
 * TARGET: the interface our shop code wants to use.
 *
 * It is a functional interface (one abstract method), which is what enables
 * the lambda "modern twist" in {@link LambdaAdapter}.
 */
@FunctionalInterface
public interface PaymentProcessor {

    /** Charge the card; amount is in cents; true when the payment went through. */
    boolean charge(String cardNumber, long amountCents);
}
