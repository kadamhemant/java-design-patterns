package dp.creational.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BuilderTest {

    @Test
    void buildsAFullyConfiguredPizza() {
        Pizza pizza = Pizza.builder().size("large").crust("thin").extraCheese().topping("ham").build();
        assertEquals("large", pizza.size());
        assertEquals("thin", pizza.crust());
        assertTrue(pizza.extraCheese());
        assertEquals(List.of("ham"), pizza.toppings());
    }

    @Test
    void optionalFieldsGetDefaults() {
        Pizza pizza = Pizza.builder().size("small").build();
        assertEquals("classic", pizza.crust());
        assertFalse(pizza.extraCheese());
        assertTrue(pizza.toppings().isEmpty());
    }

    @Test
    void resultIsImmutableEvenIfTheBuilderIsReused() {
        Pizza.Builder builder = Pizza.builder().size("medium").topping("ham");
        Pizza first = builder.build();
        builder.topping("olives");
        assertEquals(List.of("ham"), first.toppings(), "later builder calls must not leak into built objects");
        assertThrows(UnsupportedOperationException.class, () -> first.toppings().add("x"));
    }

    @Test
    void buildValidatesBeforeCreatingTheObject() {
        assertThrows(IllegalStateException.class, () -> Pizza.builder().build());
        Pizza.Builder tooMany = Pizza.builder().size("large");
        for (int i = 0; i < 6; i++) {
            tooMany.topping("t" + i);
        }
        assertThrows(IllegalStateException.class, tooMany::build);
    }

    @Test
    void directorReusesTheConstructionSequence() {
        Pizza pizza = PizzaDirector.margherita("medium");
        assertEquals(List.of("mozzarella", "basil"), pizza.toppings());
    }

    @Test
    void recordWithersReturnNewValues() {
        PizzaOrder base = PizzaOrder.of("medium");
        PizzaOrder custom = base.withCrust("stuffed").withTopping("ham");
        assertEquals(List.of(), base.toppings());
        assertEquals("classic", base.crust());
        assertEquals(new PizzaOrder("medium", "stuffed", List.of("ham")), custom);
        assertThrows(NullPointerException.class, () -> PizzaOrder.of(null));
    }
}
