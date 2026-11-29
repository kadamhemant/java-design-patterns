package dp.creational.factorymethod;

/** AFTER (Concrete Product): sends notifications as SMS, truncated to 40 characters. */
public class SmsNotifier implements Notifier {

    @Override
    public String send(String to, String message) {
        String text = message.length() > 40 ? message.substring(0, 37) + "..." : message;
        return "SMS to " + to + " | " + text;
    }
}
