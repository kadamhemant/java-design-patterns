package dp.behavioral.observer;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.observer.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: consumers hard-wired into the ticker ===");
        BeforeStockTicker before = new BeforeStockTicker();
        before.setPrice("ACME", 210);
        before.log.forEach(line -> System.out.println("  " + line));
        System.out.println("  want a mobile push too? edit the ticker   <-- tight coupling");

        System.out.println();
        System.out.println("=== AFTER: Observer ===");
        StockTicker ticker = new StockTicker("ACME", 190);
        PriceBoard board = new PriceBoard();
        PriceAlert alert = new PriceAlert(200);
        ticker.subscribe(board);
        ticker.subscribe(alert);
        ticker.setPrice(195);
        ticker.setPrice(205);
        System.out.println("  -- alert unsubscribes --");
        ticker.unsubscribe(alert);
        ticker.setPrice(215);
        System.out.println("  alerts received: " + alert.alerts().size() + "   <-- no alert for 215, it left");

        System.out.println();
        System.out.println("=== MODERN JAVA: PropertyChangeSupport + lambda listener ===");
        BeanStock stock = new BeanStock();
        stock.addPriceListener(evt ->
                System.out.println("  [Lambda] " + evt.getPropertyName() + ": " + evt.getOldValue() + " -> " + evt.getNewValue()));
        stock.setPrice(100);
        stock.setPrice(100);
        stock.setPrice(101);
        System.out.println("  (the second setPrice(100) fired nothing: value did not change)");
    }
}
