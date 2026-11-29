package dp.creational.factorymethod;

/**
 * BEFORE: the problem.
 *
 * The service decides which concrete notifier to build with an if/else chain. It is
 * coupled to every concrete class, so adding "push" means editing this method (and
 * every other method that has the same chain). The service cannot be reused or
 * tested with a different notifier without changing its source.
 */
public class NaiveNotificationService {

    public String notifyUser(String channel, String to, String message) {
        Notifier notifier;
        if (channel.equals("email")) {
            notifier = new EmailNotifier();
        } else if (channel.equals("sms")) {
            notifier = new SmsNotifier();
        } else {
            throw new IllegalArgumentException("Unknown channel: " + channel);
        }
        return notifier.send(to, message.strip());
    }
}
