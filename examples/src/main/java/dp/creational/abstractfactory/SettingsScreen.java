package dp.creational.abstractfactory;

/**
 * AFTER (Client): builds a screen from whatever factory it is given.
 *
 * It depends only on the abstract {@link UiFactory}, {@link Button} and {@link Checkbox}.
 * Swap the factory and the whole screen changes platform, with no change here.
 */
public class SettingsScreen {

    private final Button saveButton;
    private final Checkbox darkModeCheckbox;

    public SettingsScreen(UiFactory factory) {
        this.saveButton = factory.createButton();
        this.darkModeCheckbox = factory.createCheckbox();
    }

    public String render() {
        return saveButton.render() + "  " + darkModeCheckbox.render();
    }
}
