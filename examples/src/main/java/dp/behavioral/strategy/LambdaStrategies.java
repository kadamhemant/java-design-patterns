package dp.behavioral.strategy;

import java.util.Map;

/**
 * Modern Java twist: because {@link PaymentStrategy} has one abstract method, a lambda
 * <em>is</em> a strategy. New algorithms need no new class, and strategies compose
 * like ordinary functions.
 */
public final class LambdaStrategies {

    private LambdaStrategies() {}

    /** A strategy written inline as a lambda. */
    public static final PaymentStrategy APPLE_PAY = amount -> "Charged $" + amount + " with Apple Pay";

    /** A strategy that decorates another one: adds a percentage fee, then delegates. */
    public static PaymentStrategy withFee(int percent, PaymentStrategy inner) {
        return amount -> inner.pay(amount * (100 + percent) / 100);
    }

    /** Strategies in a registry replace the old if/else chain with a map lookup. */
    public static Map<String, PaymentStrategy> registry() {
        return Map.of(
                "CARD", new CreditCardPayment("4111111111111111"),
                "PAYPAL", new PayPalPayment("sam@example.com"),
                "APPLE", APPLE_PAY,
                "CRYPTO", amount -> "Charged $" + amount + " in crypto");
    }
}
