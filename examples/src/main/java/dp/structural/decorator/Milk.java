package dp.structural.decorator;

/** CONCRETE DECORATOR: adds milk. */
public class Milk extends CoffeeDecorator {

    public Milk(Coffee wrapped) {
        super(wrapped);
    }

    @Override
    public String description() {
        return wrapped.description() + " + Milk";
    }

    @Override
    public double cost() {
        return wrapped.cost() + 0.50;
    }
}
