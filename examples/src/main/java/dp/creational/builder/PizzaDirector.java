package dp.creational.builder;

/**
 * AFTER (Director): knows popular recipes, i.e. the order in which to call the builder.
 *
 * Optional in modern code, but handy when the same construction sequence is reused.
 */
public final class PizzaDirector {

    private PizzaDirector() {}

    public static Pizza margherita(String size) {
        return Pizza.builder().size(size).crust("thin").topping("mozzarella").topping("basil").build();
    }

    public static Pizza meatLovers(String size) {
        return Pizza.builder().size(size).extraCheese()
                .topping("pepperoni").topping("sausage").topping("bacon").build();
    }
}
