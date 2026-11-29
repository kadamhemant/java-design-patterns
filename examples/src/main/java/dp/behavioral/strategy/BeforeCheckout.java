package dp.behavioral.strategy;

/**
 * BEFORE: the problem.
 *
 * One method knows every payment method and picks the algorithm with an if/else chain.
 * Adding "Apple Pay" means editing (and re-testing) this class, and the chain keeps
 * growing as new rules appear. The algorithms cannot be reused or swapped at runtime.
 */
public class BeforeCheckout {

    public String pay(String method, int amount) {
        if (method.equals("CARD")) {
            return "Charged $" + amount + " to credit card";
        } else if (method.equals("PAYPAL")) {
            return "Charged $" + amount + " via PayPal";
        } else if (method.equals("CRYPTO")) {
            return "Charged $" + amount + " in crypto";
        } else {
            throw new IllegalArgumentException("Unknown payment method: " + method);
        }
    }
}
