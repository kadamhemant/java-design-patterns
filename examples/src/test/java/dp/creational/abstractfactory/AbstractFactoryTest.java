package dp.creational.abstractfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AbstractFactoryTest {

    @Test
    void windowsFactoryCreatesOnlyWindowsProducts() {
        UiFactory factory = new WinFactory();
        assertInstanceOf(WinButton.class, factory.createButton());
        assertInstanceOf(WinCheckbox.class, factory.createCheckbox());
    }

    @Test
    void macFactoryCreatesOnlyMacProducts() {
        UiFactory factory = new MacFactory();
        assertInstanceOf(MacButton.class, factory.createButton());
        assertInstanceOf(MacCheckbox.class, factory.createCheckbox());
    }

    @Test
    void clientRendersAConsistentFamilyForWhicheverFactoryItGets() {
        String win = new SettingsScreen(new WinFactory()).render();
        String mac = new SettingsScreen(new MacFactory()).render();
        assertTrue(win.contains("Windows button") && win.contains("Windows checkbox"));
        assertTrue(mac.contains("macOS button") && mac.contains("macOS checkbox"));
    }

    @Test
    void naiveScreenCanMixFamilies() {
        String mixed = new NaiveSettingsScreen().render("windows", "mac");
        assertTrue(mixed.contains("Windows button") && mixed.contains("macOS checkbox"),
                "the problem the pattern removes");
    }

    @Test
    void lambdaBasedFamilyIsAlsoAFactory() {
        UiFactory linux = WidgetKit.LINUX;
        assertEquals("< GTK button >", linux.createButton().render());
        assertEquals("[*] GTK checkbox", linux.createCheckbox().render());
    }
}
