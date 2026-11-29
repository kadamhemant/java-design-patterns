package dp.behavioral.state;

/** AFTER: a coin is in. Selecting a product dispenses it and picks the next state. */
public class HasCoinState implements VendingState {

    @Override
    public String insertCoin(VendingMachine machine) {
        return "Coin already inserted";
    }

    @Override
    public String selectProduct(VendingMachine machine) {
        machine.releaseOne();
        machine.setState(machine.stock() > 0 ? new IdleState() : new SoldOutState());
        return "Enjoy your snack";
    }
}
