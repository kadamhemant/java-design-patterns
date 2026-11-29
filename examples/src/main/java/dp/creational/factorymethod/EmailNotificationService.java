package dp.creational.factorymethod;

/** AFTER (Concrete Creator): its factory method returns an {@link EmailNotifier}. */
public class EmailNotificationService extends NotificationService {

    @Override
    protected Notifier createNotifier() {
        return new EmailNotifier();
    }
}
