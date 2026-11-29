package dp.structural.adapter;

/**
 * Modern Java twist: because {@link PaymentProcessor} has a single abstract
 * method, a lambda IS an adapter. No named adapter class is needed for
 * small, one-off conversions.
 */
public final class LambdaAdapter {

    private LambdaAdapter() {}

    public static PaymentProcessor adapt(LegacyPaymentApi legacy) {
        return (card, cents) -> legacy.makePayment(card, cents / 100.0) == LegacyPaymentApi.OK;
    }
}
