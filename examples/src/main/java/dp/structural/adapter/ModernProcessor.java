package dp.structural.adapter;

/** A provider that already speaks our {@link PaymentProcessor} language. */
public class ModernProcessor implements PaymentProcessor {

    @Override
    public boolean charge(String cardNumber, long amountCents) {
        System.out.println("  [ModernProcessor] charge(" + cardNumber + ", " + amountCents + " cents)");
        return true;
    }
}
