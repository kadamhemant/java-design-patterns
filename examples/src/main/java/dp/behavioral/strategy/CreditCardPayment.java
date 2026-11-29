package dp.behavioral.strategy;

/** AFTER: a concrete strategy. Holds only the data its own algorithm needs. */
public class CreditCardPayment implements PaymentStrategy {

    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public String pay(int amount) {
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "Charged $" + amount + " to card ****" + last4;
    }
}
