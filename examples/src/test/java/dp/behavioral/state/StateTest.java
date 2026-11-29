package dp.behavioral.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StateTest {

    @Test
    void sameEventBehavesDifferentlyPerState() {
        VendingMachine machine = new VendingMachine(2);
        assertEquals("Insert a coin first", machine.selectProduct());
        assertEquals("Coin accepted", machine.insertCoin());
        assertEquals("Coin already inserted", machine.insertCoin());
    }

    @Test
    void transitionsFollowTheLifecycle() {
        VendingMachine machine = new VendingMachine(1);
        assertEquals("IdleState", machine.stateName());
        machine.insertCoin();
        assertEquals("HasCoinState", machine.stateName());
        assertEquals("Enjoy your snack", machine.selectProduct());
        assertEquals("SoldOutState", machine.stateName());
        assertEquals(0, machine.stock());
        assertEquals("Sold out, coin returned", machine.insertCoin());
    }

    @Test
    void emptyMachineStartsSoldOut() {
        assertEquals("SoldOutState", new VendingMachine(0).stateName());
    }

    @Test
    void enumStatesAllowOnlyLegalTransitions() {
        assertEquals(OrderStatus.PAID, OrderStatus.NEW.pay());
        assertEquals(OrderStatus.DELIVERED, OrderStatus.NEW.pay().ship().deliver());
        assertEquals(OrderStatus.CANCELLED, OrderStatus.PAID.cancel());
        assertThrows(IllegalStateException.class, () -> OrderStatus.NEW.ship());
        assertThrows(IllegalStateException.class, () -> OrderStatus.SHIPPED.cancel());
        assertThrows(IllegalStateException.class, () -> OrderStatus.DELIVERED.pay());
    }
}
