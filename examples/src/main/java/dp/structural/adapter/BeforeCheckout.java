package dp.structural.adapter;

/**
 * BEFORE: the checkout talks to the legacy API directly.
 *
 * The shop's own language is "cents + boolean", but the legacy library speaks
 * "dollars + status code". That translation leaks into business code, and it
 * would have to be repeated (and branched on) for every other provider.
 */
public class BeforeCheckout {

    private final LegacyPaymentApi legacy = new LegacyPaymentApi();

    public boolean pay(String card, long cents) {
        // conversion and code-checking details leak into the checkout
        int code = legacy.makePayment(card, cents / 100.0);
        return code == LegacyPaymentApi.OK;
    }
}
