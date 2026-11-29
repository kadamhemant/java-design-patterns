package dp.creational.abstractfactory;

/** AFTER (Concrete Product): Windows-flavoured checkbox. */
public class WinCheckbox implements Checkbox {

    @Override
    public String render() {
        return "[x] Windows checkbox";
    }
}
