package dp.behavioral.chainofresponsibility;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.chainofresponsibility.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        Ticket[] tickets = {
            new Ticket("Reset password", Severity.LOW),
            new Ticket("Export fails", Severity.MEDIUM),
            new Ticket("Data corruption", Severity.HIGH),
            new Ticket("Datacenter on fire", Severity.CRITICAL),
        };

        System.out.println("=== BEFORE: one method knows the whole policy ===");
        BeforeSupport before = new BeforeSupport();
        System.out.println("  " + before.handle(tickets[0]));
        System.out.println("  " + before.handle(tickets[2]) + "   <-- adding a level means editing this method");

        System.out.println();
        System.out.println("=== AFTER: Chain of Responsibility ===");
        SupportHandler chain = new Level1Support();
        chain.setNext(new Level2Support()).setNext(new ManagerSupport());
        for (Ticket t : tickets) {
            System.out.println("  " + t.severity() + " -> " + chain.handle(t));
        }
        System.out.println("  (CRITICAL fell off the end: the chain can end with no handler)");

        System.out.println();
        System.out.println("=== MODERN JAVA: chain of lambdas + lazy stream ===");
        for (Ticket t : tickets) {
            System.out.println("  " + t.severity() + " -> " + LambdaChain.handle(LambdaChain.DEFAULT, t));
        }
    }
}
