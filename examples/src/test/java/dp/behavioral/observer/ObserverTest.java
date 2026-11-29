package dp.behavioral.observer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ObserverTest {

    @Test
    void allSubscribersAreNotified() {
        StockTicker ticker = new StockTicker("ACME", 100);
        PriceBoard board = new PriceBoard();
        PriceAlert alert = new PriceAlert(150);
        ticker.subscribe(board);
        ticker.subscribe(alert);

        ticker.setPrice(160);

        assertEquals(List.of("ACME: 100.0 -> 160.0"), board.lines());
        assertEquals(1, alert.alerts().size());
    }

    @Test
    void unsubscribedObserverGetsNothing() {
        StockTicker ticker = new StockTicker("ACME", 100);
        PriceBoard board = new PriceBoard();
        ticker.subscribe(board);
        ticker.setPrice(101);
        ticker.unsubscribe(board);
        ticker.setPrice(102);
        assertEquals(1, board.lines().size());
    }

    @Test
    void observerCanUnsubscribeItselfDuringNotification() {
        StockTicker ticker = new StockTicker("ACME", 100);
        List<Double> seen = new ArrayList<>();
        StockObserver[] once = new StockObserver[1];
        once[0] = (symbol, oldPrice, newPrice) -> {
            seen.add(newPrice);
            ticker.unsubscribe(once[0]);
        };
        ticker.subscribe(once[0]);
        ticker.setPrice(1);
        ticker.setPrice(2);
        assertEquals(List.of(1.0), seen);
    }

    @Test
    void propertyChangeSupportTwistOnlyFiresOnRealChange() {
        BeanStock stock = new BeanStock();
        List<Object> news = new ArrayList<>();
        stock.addPriceListener(evt -> news.add(evt.getNewValue()));
        stock.setPrice(5);
        stock.setPrice(5);
        stock.setPrice(6);
        assertEquals(List.of(5.0, 6.0), news);
        assertTrue(news.size() == 2);
    }
}
