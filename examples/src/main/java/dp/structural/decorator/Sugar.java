package dp.structural.decorator;

/** CONCRETE DECORATOR: adds sugar. */
public class Sugar extends CoffeeDecorator {

    public Sugar(Coffee wrapped) {
        super(wrapped);
    }

    @Override
    public String description() {
        return wrapped.description() + " + Sugar";
    }

    @Override
    public double cost() {
        return wrapped.cost() + 0.20;
    }
}
