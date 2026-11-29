package dp.creational.factorymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FactoryMethodTest {

    @Test
    void eachCreatorReturnsItsOwnProductType() {
        assertInstanceOf(EmailNotifier.class, new EmailNotificationService().createNotifier());
        assertInstanceOf(SmsNotifier.class, new SmsNotificationService().createNotifier());
    }

    @Test
    void creatorUsesWhateverTheFactoryMethodReturns() {
        // A test double: the shared workflow works with any product, no source change needed.
        NotificationService service = new NotificationService() {
            @Override
            protected Notifier createNotifier() {
                return (to, message) -> "FAKE " + to + ":" + message;
            }
        };
        assertEquals("FAKE bob:hello", service.notifyUser("bob", "  hello  "));
    }

    @Test
    void factoryMethodIsCalledForEveryRequest() {
        EmailNotificationService service = new EmailNotificationService();
        assertNotSame(service.createNotifier(), service.createNotifier());
    }

    @Test
    void sharedWorkflowValidatesInput() {
        assertThrows(IllegalArgumentException.class, () -> new SmsNotificationService().notifyUser("x", "   "));
    }

    @Test
    void smsTruncatesLongMessages() {
        String receipt = new SmsNotificationService().notifyUser("x", "a".repeat(100));
        assertTrue(receipt.endsWith("..."));
    }

    @Test
    void staticFactoryBuildsByChannelName() {
        assertInstanceOf(EmailNotifier.class, Notifiers.create("email"));
        assertEquals("PUSH to ana | hi", Notifiers.create("push").send("ana", "hi"));
        assertThrows(IllegalArgumentException.class, () -> Notifiers.create("pigeon"));
    }
}
