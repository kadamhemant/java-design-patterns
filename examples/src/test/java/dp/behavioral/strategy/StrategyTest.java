package dp.behavioral.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrategyTest {

    @Test
    void contextDelegatesToTheCurrentStrategy() {
        ShoppingCart cart = new ShoppingCart(new CreditCardPayment("4111111111111234"));
        cart.add(30);
        cart.add(20);
        assertEquals(50, cart.total());
        assertTrue(cart.checkout().contains("card ****1234"));
    }

    @Test
    void strategyCanBeSwappedAtRuntime() {
        ShoppingCart cart = new ShoppingCart(new CreditCardPayment("4111111111111234"));
        cart.add(10);
        String viaCard = cart.checkout();
        cart.setPaymentStrategy(new PayPalPayment("a@b.c"));
        String viaPayPal = cart.checkout();
        assertTrue(viaCard.contains("card"));
        assertTrue(viaPayPal.contains("PayPal"));
    }

    @Test
    void lambdasAreStrategiesToo() {
        ShoppingCart cart = new ShoppingCart(amount -> "custom:" + amount);
        cart.add(25);
        assertEquals("custom:25", cart.checkout());
        assertEquals("Charged $110 with Apple Pay",
                LambdaStrategies.withFee(10, LambdaStrategies.APPLE_PAY).pay(100));
    }

    @Test
    void registryReplacesTheIfElseChain() {
        assertEquals("Charged $5 in crypto", LambdaStrategies.registry().get("CRYPTO").pay(5));
    }
}
