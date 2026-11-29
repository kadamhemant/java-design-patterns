package dp.creational.builder;

/**
 * BEFORE: the problem.
 *
 * Telescoping constructors: one overload per combination of options. Call sites such
 * as {@code new NaivePizza("large", "thin", true, false, true)} are unreadable (which
 * boolean is which?), the order of arguments is easy to get wrong, and the setters
 * make the object mutable, so it can be half-built and changed after the fact.
 */
public class NaivePizza {

    private String size;
    private String crust;
    private boolean extraCheese;
    private boolean pepperoni;
    private boolean mushrooms;

    public NaivePizza(String size) {
        this(size, "classic");
    }

    public NaivePizza(String size, String crust) {
        this(size, crust, false);
    }

    public NaivePizza(String size, String crust, boolean extraCheese) {
        this(size, crust, extraCheese, false, false);
    }

    public NaivePizza(String size, String crust, boolean extraCheese, boolean pepperoni, boolean mushrooms) {
        this.size = size;
        this.crust = crust;
        this.extraCheese = extraCheese;
        this.pepperoni = pepperoni;
        this.mushrooms = mushrooms;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return "NaivePizza[" + size + ", " + crust + ", extraCheese=" + extraCheese
                + ", pepperoni=" + pepperoni + ", mushrooms=" + mushrooms + "]";
    }
}
