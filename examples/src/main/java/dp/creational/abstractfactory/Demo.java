package dp.creational.abstractfactory;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.creational.abstractfactory.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: each widget picks its own platform ===");
        NaiveSettingsScreen naive = new NaiveSettingsScreen();
        System.out.println("  consistent: " + naive.render("windows", "windows"));
        System.out.println("  mismatched: " + naive.render("windows", "mac") + "   <-- nothing prevents mixed families");

        System.out.println();
        System.out.println("=== AFTER: Abstract Factory, one factory per family ===");
        UiFactory factory = chooseFactoryFor(System.getProperty("os.name", "").toLowerCase());
        System.out.println("  detected factory: " + factory.getClass().getSimpleName());
        System.out.println("  " + new SettingsScreen(factory).render());
        System.out.println("  Windows family: " + new SettingsScreen(new WinFactory()).render());
        System.out.println("  macOS family:   " + new SettingsScreen(new MacFactory()).render()
                + "   <-- same client, different family, always consistent");

        System.out.println();
        System.out.println("=== MODERN JAVA: family as a record of lambdas ===");
        System.out.println("  " + new SettingsScreen(WidgetKit.LINUX).render() + "   <-- new platform, no new classes");
    }

    /** The only place that knows about concrete factories: chosen once, at startup. */
    private static UiFactory chooseFactoryFor(String osName) {
        return osName.contains("win") ? new WinFactory() : new MacFactory();
    }
}
