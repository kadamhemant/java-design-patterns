package dp.behavioral.strategy;

/** AFTER: another concrete strategy, interchangeable with the others. */
public class PayPalPayment implements PaymentStrategy {

    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public String pay(int amount) {
        return "Charged $" + amount + " via PayPal account " + email;
    }
}
