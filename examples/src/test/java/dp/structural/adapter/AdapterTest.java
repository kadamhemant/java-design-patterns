package dp.structural.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdapterTest {

    @Test
    void adapterIsATargetThatWrapsTheAdaptee() {
        PaymentProcessor p = new LegacyPaymentAdapter(new LegacyPaymentApi());
        assertInstanceOf(PaymentProcessor.class, p);
    }

    @Test
    void adapterConvertsCentsToDollars() {
        LegacyPaymentApi legacy = new LegacyPaymentApi();
        new LegacyPaymentAdapter(legacy).charge("4111", 1999);
        assertEquals(19.99, legacy.lastDollars(), 1e-9);
    }

    @Test
    void adapterMapsStatusCodesToBoolean() {
        PaymentProcessor p = new LegacyPaymentAdapter(new LegacyPaymentApi());
        assertTrue(p.charge("4111", 100));
        assertFalse(p.charge("5500", 100));
    }

    @Test
    void clientWorksWithAnyProcessor() {
        assertEquals("PAID", new CheckoutService(new ModernProcessor()).pay("4111", 100));
        assertEquals("PAID", new CheckoutService(new LegacyPaymentAdapter(new LegacyPaymentApi())).pay("4111", 100));
        assertEquals("DECLINED", new CheckoutService(new LegacyPaymentAdapter(new LegacyPaymentApi())).pay("5", 100));
    }

    @Test
    void lambdaAdapterBehavesLikeTheClassAdapter() {
        LegacyPaymentApi legacy = new LegacyPaymentApi();
        PaymentProcessor p = LambdaAdapter.adapt(legacy);
        assertTrue(p.charge("4111", 250));
        assertEquals(2.50, legacy.lastDollars(), 1e-9);
        assertFalse(p.charge("5500", 250));
    }
}
