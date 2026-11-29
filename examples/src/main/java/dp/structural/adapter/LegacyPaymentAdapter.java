package dp.structural.adapter;

/**
 * AFTER: the ADAPTER. It implements the Target ({@link PaymentProcessor}) and
 * wraps the Adaptee ({@link LegacyPaymentApi}), translating each call:
 * cents become dollars, and the status code becomes a boolean.
 */
public class LegacyPaymentAdapter implements PaymentProcessor {

    private final LegacyPaymentApi legacy;

    public LegacyPaymentAdapter(LegacyPaymentApi legacy) {
        this.legacy = legacy;
    }

    @Override
    public boolean charge(String cardNumber, long amountCents) {
        double dollars = amountCents / 100.0;
        return legacy.makePayment(cardNumber, dollars) == LegacyPaymentApi.OK;
    }
}
