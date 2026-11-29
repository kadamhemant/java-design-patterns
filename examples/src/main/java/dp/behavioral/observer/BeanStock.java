package dp.behavioral.observer;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Modern Java twist: the JDK already ships the Observer plumbing. {@link PropertyChangeSupport}
 * manages the listener list and the notification loop, and because
 * {@link PropertyChangeListener} has one method, listeners can be lambdas.
 */
public class BeanStock {

    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    private double price;

    public void addPriceListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener("price", listener);
    }

    public void setPrice(double newPrice) {
        double old = this.price;
        this.price = newPrice;
        support.firePropertyChange("price", old, newPrice);   // only fires if old != new
    }
}
