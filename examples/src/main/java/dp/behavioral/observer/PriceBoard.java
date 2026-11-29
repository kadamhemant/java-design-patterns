package dp.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/** AFTER: a concrete observer that shows every price update on a board. */
public class PriceBoard implements StockObserver {

    private final List<String> lines = new ArrayList<>();

    @Override
    public void onPriceChange(String symbol, double oldPrice, double newPrice) {
        String line = symbol + ": " + oldPrice + " -> " + newPrice;
        lines.add(line);
        System.out.println("  [Board] " + line);
    }

    public List<String> lines() {
        return lines;
    }
}
