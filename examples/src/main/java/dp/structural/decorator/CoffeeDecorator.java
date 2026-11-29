package dp.structural.decorator;

/**
 * AFTER: the DECORATOR base class. It IS a {@link Coffee} and it HAS a Coffee,
 * and forwards everything to it. Subclasses add behavior before or after
 * delegating.
 */
public abstract class CoffeeDecorator implements Coffee {

    protected final Coffee wrapped;

    protected CoffeeDecorator(Coffee wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String description() {
        return wrapped.description();
    }

    @Override
    public double cost() {
        return wrapped.cost();
    }
}
