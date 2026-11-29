package dp.creational.singleton;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.creational.singleton.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: plain class, every caller makes its own copy ===");
        NaiveConfig fromUi = new NaiveConfig();
        NaiveConfig fromWorker = new NaiveConfig();
        fromUi.set("app.mode", "production");
        System.out.println("  same object?          " + (fromUi == fromWorker));
        System.out.println("  UI sees mode:         " + fromUi.get("app.mode"));
        System.out.println("  Worker sees mode:     " + fromWorker.get("app.mode") + "   <-- out of sync!");

        System.out.println();
        System.out.println("=== AFTER: Singleton (holder idiom) ===");
        System.out.println("  (nothing is created until the first getInstance() call)");
        AppConfig a = AppConfig.getInstance();
        AppConfig b = AppConfig.getInstance();
        a.set("app.mode", "production");
        System.out.println("  same object?          " + (a == b));
        System.out.println("  A sees mode:          " + a.get("app.mode"));
        System.out.println("  B sees mode:          " + b.get("app.mode") + "   <-- shared state");

        System.out.println();
        System.out.println("=== MODERN JAVA: enum Singleton ===");
        EnumConfig e1 = EnumConfig.INSTANCE;
        EnumConfig e2 = EnumConfig.INSTANCE;
        e1.set("app.mode", "staging");
        System.out.println("  same object?          " + (e1 == e2));
        System.out.println("  e2 sees mode:         " + e2.get("app.mode"));
    }
}
