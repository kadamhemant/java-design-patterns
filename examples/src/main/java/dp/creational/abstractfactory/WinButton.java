package dp.creational.abstractfactory;

/** AFTER (Concrete Product): Windows-flavoured button. */
public class WinButton implements Button {

    @Override
    public String render() {
        return "[ Windows button ]";
    }
}
