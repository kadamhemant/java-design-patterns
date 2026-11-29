package dp.creational.builder;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.creational.builder.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: telescoping constructor ===");
        NaivePizza confusing = new NaivePizza("large", "thin", true, false, true);
        System.out.println("  " + confusing + "   <-- which boolean is which?");
        confusing.setSize("small");
        System.out.println("  " + confusing + "   <-- mutable: changed after creation");

        System.out.println();
        System.out.println("=== AFTER: Builder ===");
        Pizza pizza = Pizza.builder()
                .size("large")
                .crust("thin")
                .extraCheese()
                .topping("mushrooms")
                .topping("olives")
                .build();
        System.out.println("  " + pizza + "   <-- every option is named");
        System.out.println("  Director: " + PizzaDirector.margherita("medium"));
        try {
            Pizza.builder().topping("ham").build();
        } catch (IllegalStateException e) {
            System.out.println("  invalid build -> " + e.getMessage() + "   <-- validated before the object exists");
        }

        System.out.println();
        System.out.println("=== MODERN JAVA: record with wither methods ===");
        PizzaOrder base = PizzaOrder.of("medium");
        PizzaOrder custom = base.withCrust("stuffed").withTopping("ham").withTopping("pineapple");
        System.out.println("  base:   " + base);
        System.out.println("  custom: " + custom + "   <-- new value each step, base untouched");
    }
}
