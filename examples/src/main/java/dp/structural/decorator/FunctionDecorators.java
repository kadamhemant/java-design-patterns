package dp.structural.decorator;

import java.util.function.UnaryOperator;

/**
 * Modern Java twist: a decorator is just a function {@code Coffee -> Coffee}.
 * Chain them with {@code andThen} (the same idea as {@code Function.andThen})
 * and apply the whole recipe to a base drink.
 */
public final class FunctionDecorators {

    private FunctionDecorators() {}

    public static final UnaryOperator<Coffee> MILK = Milk::new;
    public static final UnaryOperator<Coffee> SUGAR = Sugar::new;
    public static final UnaryOperator<Coffee> WHIP = Whip::new;

    /** Composes decorators left to right: first to be applied is first in the list. */
    @SafeVarargs
    public static UnaryOperator<Coffee> recipe(UnaryOperator<Coffee>... steps) {
        UnaryOperator<Coffee> result = c -> c;
        for (UnaryOperator<Coffee> step : steps) {
            UnaryOperator<Coffee> previous = result;
            result = c -> step.apply(previous.apply(c));
        }
        return result;
    }
}
