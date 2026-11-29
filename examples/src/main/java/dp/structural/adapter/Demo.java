package dp.structural.adapter;

/**
 * Client: shows the leaky "before" and the adapted "after".
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.adapter.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: checkout is tied to the legacy API ===");
        BeforeCheckout before = new BeforeCheckout();
        System.out.println("  paid? " + before.pay("4111-1111", 1999) + "   <-- cents/dollars/status-code juggling lives here");

        System.out.println();
        System.out.println("=== AFTER: Adapter makes the legacy API look like PaymentProcessor ===");
        CheckoutService legacyShop = new CheckoutService(new LegacyPaymentAdapter(new LegacyPaymentApi()));
        System.out.println("  legacy via adapter:  " + legacyShop.pay("4111-1111", 1999));
        System.out.println("  legacy (bad card):   " + legacyShop.pay("5500-0000", 500) + "   <-- code 51 mapped to DECLINED");

        CheckoutService modernShop = new CheckoutService(new ModernProcessor());
        System.out.println("  modern provider:     " + modernShop.pay("4111-1111", 1999) + "   <-- same CheckoutService, no changes");

        System.out.println();
        System.out.println("=== MODERN JAVA: a lambda as the adapter ===");
        CheckoutService lambdaShop = new CheckoutService(LambdaAdapter.adapt(new LegacyPaymentApi()));
        System.out.println("  legacy via lambda:   " + lambdaShop.pay("4111-1111", 250));
    }
}
