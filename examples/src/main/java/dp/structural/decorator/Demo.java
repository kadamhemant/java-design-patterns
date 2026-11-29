package dp.structural.decorator;

import java.util.function.Function;

/**
 * Client: stacks add-ons around a coffee at runtime.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.decorator.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: a subclass for every combination ===");
        BeforeCoffee.Espresso e = new BeforeCoffee.EspressoWithMilkAndSugar();
        System.out.println("  EspressoWithMilkAndSugar costs " + e.cost() + "   <-- 8 classes for 3 add-ons, 16 for 4...");

        System.out.println();
        System.out.println("=== AFTER: Decorator, wrap objects at runtime ===");
        Coffee order = new Whip(new Sugar(new Milk(new Espresso())));
        print(order);

        Coffee doubleMilk = new Milk(new Milk(new Espresso()));
        print(doubleMilk);
        System.out.println("  ^ the same decorator twice: impossible with the subclass approach");

        System.out.println();
        System.out.println("=== MODERN JAVA: decorators as composed functions ===");
        Function<Coffee, Coffee> recipe = FunctionDecorators.MILK
                .andThen(FunctionDecorators.SUGAR)
                .andThen(FunctionDecorators.WHIP);
        print(recipe.apply(new Espresso()));
    }

    private static void print(Coffee c) {
        System.out.printf("  %-34s $%.2f%n", c.description(), c.cost());
    }
}
