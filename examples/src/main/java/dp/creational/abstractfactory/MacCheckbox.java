package dp.creational.abstractfactory;

/** AFTER (Concrete Product): macOS-flavoured checkbox. */
public class MacCheckbox implements Checkbox {

    @Override
    public String render() {
        return "(v) macOS checkbox";
    }
}
