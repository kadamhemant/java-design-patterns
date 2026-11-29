package dp.creational.abstractfactory;

/** AFTER (Concrete Factory): creates the Windows family. */
public class WinFactory implements UiFactory {

    @Override
    public Button createButton() {
        return new WinButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WinCheckbox();
    }
}
