package dp.creational.abstractfactory;

import java.util.function.Supplier;

/**
 * Modern Java twist: a family of products as a record of {@code Supplier}s.
 *
 * Button and Checkbox each have one method, so lambdas can implement them. A new
 * platform becomes one constant instead of a factory class plus a class per product.
 * The classic form is still better when products have many methods or real state.
 */
public record WidgetKit(String name, Supplier<Button> button, Supplier<Checkbox> checkbox) implements UiFactory {

    public static final WidgetKit LINUX = new WidgetKit(
            "linux",
            () -> () -> "< GTK button >",
            () -> () -> "[*] GTK checkbox");

    @Override
    public Button createButton() {
        return button.get();
    }

    @Override
    public Checkbox createCheckbox() {
        return checkbox.get();
    }
}
