package dp.structural.decorator;

/**
 * BEFORE: one subclass per combination of add-ons.
 *
 * With 3 add-ons there are already 2^3 = 8 combinations (and "double milk" is
 * not even counted). Every new add-on doubles the number of classes.
 */
public class BeforeCoffee {

    public static class Espresso {
        public double cost() { return 2.00; }
    }

    public static class EspressoWithMilk extends Espresso {
        @Override public double cost() { return super.cost() + 0.50; }
    }

    public static class EspressoWithSugar extends Espresso {
        @Override public double cost() { return super.cost() + 0.20; }
    }

    public static class EspressoWithMilkAndSugar extends EspressoWithMilk {
        @Override public double cost() { return super.cost() + 0.20; }
    }

    // ... EspressoWithWhip, EspressoWithMilkAndWhip, EspressoWithSugarAndWhip,
    //     EspressoWithMilkAndSugarAndWhip ... and so on, forever.
}
