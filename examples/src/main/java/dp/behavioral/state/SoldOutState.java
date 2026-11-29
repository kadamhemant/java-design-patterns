package dp.behavioral.state;

/** AFTER: nothing left. Every event is politely refused. */
public class SoldOutState implements VendingState {

    @Override
    public String insertCoin(VendingMachine machine) {
        return "Sold out, coin returned";
    }

    @Override
    public String selectProduct(VendingMachine machine) {
        return "Sold out";
    }
}
