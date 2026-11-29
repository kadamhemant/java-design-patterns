package dp.structural.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

class DecoratorTest {

    @Test
    void decoratorsAddCostAndDescription() {
        Coffee c = new Sugar(new Milk(new Espresso()));
        assertEquals(2.70, c.cost(), 1e-9);
        assertEquals("Espresso + Milk + Sugar", c.description());
    }

    @Test
    void decoratorsAreStillCoffees() {
        assertInstanceOf(Coffee.class, new Whip(new Espresso()));
    }

    @Test
    void sameDecoratorCanBeStackedTwice() {
        Coffee c = new Milk(new Milk(new Espresso()));
        assertEquals(3.00, c.cost(), 1e-9);
        assertEquals("Espresso + Milk + Milk", c.description());
    }

    @Test
    void wrappingDoesNotChangeTheInnerObject() {
        Coffee base = new Espresso();
        new Whip(base);
        assertEquals(2.00, base.cost(), 1e-9);
    }

    @Test
    void functionRecipeEqualsManualWrapping() {
        Coffee viaFunctions = FunctionDecorators
                .recipe(FunctionDecorators.MILK, FunctionDecorators.SUGAR, FunctionDecorators.WHIP)
                .apply(new Espresso());
        Coffee manual = new Whip(new Sugar(new Milk(new Espresso())));
        assertEquals(manual.cost(), viaFunctions.cost(), 1e-9);
        assertEquals(manual.description(), viaFunctions.description());
    }

    @Test
    void andThenChainingWorksOnUnaryOperators() {
        Coffee c = FunctionDecorators.MILK.andThen(FunctionDecorators.WHIP).apply(new Espresso());
        assertEquals("Espresso + Milk + Whip", c.description());
    }
}
