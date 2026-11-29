package dp.creational.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Modern Java twist: a record with "wither" methods instead of a separate builder class.
 *
 * Records are immutable and validate in the compact constructor. Each {@code with...}
 * call returns a NEW record, so the chain reads like a builder but needs no mutable
 * helper object. (The JDK's own {@code HttpRequest.newBuilder()} is the classic form.)
 */
public record PizzaOrder(String size, String crust, List<String> toppings) {

    public PizzaOrder {
        Objects.requireNonNull(size, "size is required");
        Objects.requireNonNull(crust, "crust");
        toppings = List.copyOf(toppings);
    }

    /** Required fields in the factory method, defaults for the rest. */
    public static PizzaOrder of(String size) {
        return new PizzaOrder(size, "classic", List.of());
    }

    public PizzaOrder withCrust(String crust) {
        return new PizzaOrder(size, crust, toppings);
    }

    public PizzaOrder withTopping(String topping) {
        List<String> more = new ArrayList<>(toppings);
        more.add(topping);
        return new PizzaOrder(size, crust, more);
    }
}
