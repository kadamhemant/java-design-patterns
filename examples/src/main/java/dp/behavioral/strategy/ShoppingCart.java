package dp.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

/**
 * AFTER: the Context.
 *
 * The cart delegates the payment to whatever {@link PaymentStrategy} it currently holds.
 * It never checks which concrete payment method it is talking to, and the strategy can
 * be swapped at runtime with {@link #setPaymentStrategy}.
 */
public class ShoppingCart {

    private final List<Integer> prices = new ArrayList<>();
    private PaymentStrategy paymentStrategy;

    public ShoppingCart(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void add(int price) {
        prices.add(price);
    }

    public int total() {
        return prices.stream().mapToInt(Integer::intValue).sum();
    }

    public String checkout() {
        return paymentStrategy.pay(total());
    }
}
