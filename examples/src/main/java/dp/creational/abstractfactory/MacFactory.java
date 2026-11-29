package dp.creational.abstractfactory;

/** AFTER (Concrete Factory): creates the macOS family. */
public class MacFactory implements UiFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
