package dp.behavioral.strategy;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.strategy.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: if/else chain inside one method ===");
        BeforeCheckout before = new BeforeCheckout();
        System.out.println("  " + before.pay("CARD", 60));
        System.out.println("  " + before.pay("PAYPAL", 60));
        System.out.println("  new method (Apple Pay)? edit BeforeCheckout   <-- every change touches old code");

        System.out.println();
        System.out.println("=== AFTER: Strategy objects ===");
        ShoppingCart cart = new ShoppingCart(new CreditCardPayment("4111111111111111"));
        cart.add(40);
        cart.add(20);
        System.out.println("  cart total: $" + cart.total());
        System.out.println("  " + cart.checkout());
        cart.setPaymentStrategy(new PayPalPayment("sam@example.com"));
        System.out.println("  " + cart.checkout() + "   <-- swapped at runtime, cart code unchanged");

        System.out.println();
        System.out.println("=== MODERN JAVA: lambdas as strategies ===");
        cart.setPaymentStrategy(LambdaStrategies.APPLE_PAY);
        System.out.println("  " + cart.checkout());
        cart.setPaymentStrategy(LambdaStrategies.withFee(10, LambdaStrategies.APPLE_PAY));
        System.out.println("  " + cart.checkout() + "   <-- 10% fee strategy wraps another strategy");
        cart.setPaymentStrategy(LambdaStrategies.registry().get("CRYPTO"));
        System.out.println("  " + cart.checkout());
    }
}
