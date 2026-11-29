package dp.creational.factorymethod;

/** AFTER (Concrete Product): sends notifications as e-mails. */
public class EmailNotifier implements Notifier {

    @Override
    public String send(String to, String message) {
        return "EMAIL to " + to + " | subject: Notification | body: " + message;
    }
}
