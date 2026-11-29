package dp.creational.factorymethod;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.creational.factorymethod.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: if/else chain picks the concrete class ===");
        NaiveNotificationService naive = new NaiveNotificationService();
        System.out.println("  " + naive.notifyUser("email", "ana@example.com", "Your order has shipped"));
        System.out.println("  " + naive.notifyUser("sms", "+1-555-0100", "Your order has shipped"));
        try {
            naive.notifyUser("push", "ana", "hi");
        } catch (IllegalArgumentException e) {
            System.out.println("  push -> " + e.getMessage() + "   <-- must edit the service to add a channel");
        }

        System.out.println();
        System.out.println("=== AFTER: Factory Method, subclasses choose the product ===");
        NotificationService[] services = {new EmailNotificationService(), new SmsNotificationService()};
        for (NotificationService service : services) {
            // Same client code, different product: the factory method decides.
            String receipt = service.notifyUser("ana", "  Your order #1042 has shipped and arrives on Friday  ");
            System.out.println("  " + service.getClass().getSimpleName() + " -> " + receipt);
        }

        System.out.println();
        System.out.println("=== MODERN JAVA: static factory + lambdas ===");
        System.out.println("  " + Notifiers.create("push").send("ana", "Order shipped") + "   <-- new channel, no new class");
    }
}
