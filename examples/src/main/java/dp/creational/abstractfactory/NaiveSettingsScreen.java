package dp.creational.abstractfactory;

/**
 * BEFORE: the problem.
 *
 * The screen picks each widget with its own platform check. Platform knowledge is
 * scattered through the UI code, every new widget or platform means editing these
 * if/else chains, and nothing stops a caller from passing different platforms and
 * ending up with a mismatched, inconsistent UI.
 */
public class NaiveSettingsScreen {

    public String render(String buttonPlatform, String checkboxPlatform) {
        Button button = buttonPlatform.equals("windows") ? new WinButton() : new MacButton();
        Checkbox checkbox = checkboxPlatform.equals("windows") ? new WinCheckbox() : new MacCheckbox();
        return button.render() + "  " + checkbox.render();
    }
}
