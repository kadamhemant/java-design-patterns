package dp.structural.decorator;

/** CONCRETE DECORATOR: adds whipped cream. */
public class Whip extends CoffeeDecorator {

    public Whip(Coffee wrapped) {
        super(wrapped);
    }

    @Override
    public String description() {
        return wrapped.description() + " + Whip";
    }

    @Override
    public double cost() {
        return wrapped.cost() + 0.70;
    }
}
