package dp.structural.adapter;

/**
 * ADAPTEE: an old third-party payment library we cannot change.
 *
 * Its API is "incompatible" with what our shop expects: it takes dollars as a
 * double and answers with a numeric status code instead of true/false.
 */
public class LegacyPaymentApi {

    public static final int OK = 0;
    public static final int DECLINED = 51;

    private double lastDollars;

    /** Returns 0 on success, or a legacy error code. */
    public int makePayment(String cardNumber, double dollars) {
        this.lastDollars = dollars;
        System.out.println("  [LegacyPaymentApi] makePayment(" + cardNumber + ", $" + dollars + ")");
        return cardNumber.startsWith("4") ? OK : DECLINED;
    }

    public double lastDollars() {
        return lastDollars;
    }
}
