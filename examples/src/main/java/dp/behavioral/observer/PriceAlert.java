package dp.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/** AFTER: a second, unrelated observer. It only reacts when a threshold is crossed. */
public class PriceAlert implements StockObserver {

    private final double threshold;
    private final List<String> alerts = new ArrayList<>();

    public PriceAlert(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public void onPriceChange(String symbol, double oldPrice, double newPrice) {
        if (newPrice > threshold) {
            String alert = symbol + " crossed " + threshold + " (now " + newPrice + ")";
            alerts.add(alert);
            System.out.println("  [Alert] " + alert);
        }
    }

    public List<String> alerts() {
        return alerts;
    }
}
