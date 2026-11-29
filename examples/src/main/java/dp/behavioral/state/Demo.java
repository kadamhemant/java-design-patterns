package dp.behavioral.state;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.state.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: if/else on a status string ===");
        BeforeVendingMachine before = new BeforeVendingMachine(1);
        System.out.println("  select first : " + before.selectProduct());
        System.out.println("  insert coin  : " + before.insertCoin());
        System.out.println("  select       : " + before.selectProduct());
        System.out.println("  insert coin  : " + before.insertCoin() + "   <-- every method re-checks the status");

        System.out.println();
        System.out.println("=== AFTER: State objects ===");
        VendingMachine machine = new VendingMachine(1);
        System.out.println("  state: " + machine.stateName());
        System.out.println("  select first : " + machine.selectProduct());
        System.out.println("  insert coin  : " + machine.insertCoin() + "   -> " + machine.stateName());
        System.out.println("  insert again : " + machine.insertCoin());
        System.out.println("  select       : " + machine.selectProduct() + "   -> " + machine.stateName());
        System.out.println("  insert coin  : " + machine.insertCoin() + "   <-- behavior changed with the state");

        System.out.println();
        System.out.println("=== MODERN JAVA: enum state machine ===");
        OrderStatus status = OrderStatus.NEW;
        status = status.pay();
        System.out.println("  NEW -> pay     -> " + status);
        status = status.ship();
        System.out.println("  PAID -> ship   -> " + status);
        try {
            status.cancel();
        } catch (IllegalStateException e) {
            System.out.println("  " + e.getMessage() + "   <-- illegal transition rejected");
        }
        System.out.println("  SHIPPED -> deliver -> " + status.deliver());
    }
}
