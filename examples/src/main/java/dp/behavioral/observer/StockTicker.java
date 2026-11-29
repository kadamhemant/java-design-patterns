package dp.behavioral.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * AFTER: the Subject.
 *
 * Keeps a list of observers and notifies all of them when the price changes. It knows
 * nothing about what the observers do. A copy-on-write list lets an observer
 * unsubscribe from inside its own callback without a ConcurrentModificationException.
 */
public class StockTicker {

    private final List<StockObserver> observers = new CopyOnWriteArrayList<>();
    private final String symbol;
    private double price;

    public StockTicker(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
    }

    public void subscribe(StockObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(StockObserver observer) {
        observers.remove(observer);
    }

    public void setPrice(double newPrice) {
        double old = this.price;
        this.price = newPrice;
        for (StockObserver observer : observers) {
            observer.onPriceChange(symbol, old, newPrice);
        }
    }
}
