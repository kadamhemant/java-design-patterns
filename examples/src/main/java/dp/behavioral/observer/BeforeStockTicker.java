package dp.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * BEFORE: the problem.
 *
 * The ticker hard-codes every party that cares about a price change. Adding a mobile
 * push notification means editing {@code setPrice}, and nobody can subscribe or
 * unsubscribe at runtime. The ticker is welded to its consumers.
 */
public class BeforeStockTicker {

    public final List<String> log = new ArrayList<>();
    private double price;

    public void setPrice(String symbol, double newPrice) {
        this.price = newPrice;
        log.add("[Board] " + symbol + " = " + price);          // hard-wired consumer 1
        if (price > 200) {
            log.add("[Alert] " + symbol + " above 200!");        // hard-wired consumer 2
        }
        // a third consumer (mobile push)? edit this method...
    }
}
