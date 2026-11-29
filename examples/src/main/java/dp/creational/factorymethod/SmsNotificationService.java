package dp.creational.factorymethod;

/** AFTER (Concrete Creator): its factory method returns an {@link SmsNotifier}. */
public class SmsNotificationService extends NotificationService {

    @Override
    protected Notifier createNotifier() {
        return new SmsNotifier();
    }
}
