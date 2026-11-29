package dp.structural.adapter;

/**
 * AFTER (client side): the checkout only knows {@link PaymentProcessor}.
 * Legacy, modern or future providers plug in without touching this class.
 */
public class CheckoutService {

    private final PaymentProcessor processor;

    public CheckoutService(PaymentProcessor processor) {
        this.processor = processor;
    }

    public String pay(String card, long cents) {
        return processor.charge(card, cents) ? "PAID" : "DECLINED";
    }
}
