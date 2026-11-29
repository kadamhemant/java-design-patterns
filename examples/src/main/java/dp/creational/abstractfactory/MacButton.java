package dp.creational.abstractfactory;

/** AFTER (Concrete Product): macOS-flavoured button. */
public class MacButton implements Button {

    @Override
    public String render() {
        return "( macOS button )";
    }
}
