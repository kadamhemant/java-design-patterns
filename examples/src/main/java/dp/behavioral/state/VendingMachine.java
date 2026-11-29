package dp.behavioral.state;

/**
 * AFTER: the Context.
 *
 * Holds the current {@link VendingState} and forwards every event to it. There is no
 * if/else on a status: the state object <em>is</em> the behavior, and states change
 * the machine by calling {@link #setState}.
 */
public class VendingMachine {

    private VendingState state;
    private int stock;

    public VendingMachine(int stock) {
        this.stock = stock;
        this.state = stock > 0 ? new IdleState() : new SoldOutState();
    }

    public String insertCoin() {
        return state.insertCoin(this);
    }

    public String selectProduct() {
        return state.selectProduct(this);
    }

    void setState(VendingState state) {
        this.state = state;
    }

    void releaseOne() {
        stock--;
    }

    public int stock() {
        return stock;
    }

    public String stateName() {
        return state.getClass().getSimpleName();
    }
}
