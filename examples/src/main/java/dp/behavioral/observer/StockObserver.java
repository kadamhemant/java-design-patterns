package dp.behavioral.observer;

/** AFTER: the Observer interface. Subjects know observers only through this one method. */
public interface StockObserver {

    void onPriceChange(String symbol, double oldPrice, double newPrice);
}
