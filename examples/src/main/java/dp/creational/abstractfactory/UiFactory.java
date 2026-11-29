package dp.creational.abstractfactory;

/**
 * AFTER (Abstract Factory): one creation method per product in the family.
 *
 * Everything a factory returns belongs to the same family, so a client that receives a
 * {@code UiFactory} cannot accidentally mix a Windows button with a macOS checkbox.
 */
public interface UiFactory {

    Button createButton();

    Checkbox createCheckbox();
}
