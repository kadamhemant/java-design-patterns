package dp.behavioral.state;

/** AFTER: waiting for a coin. Inserting one moves the machine to {@link HasCoinState}. */
public class IdleState implements VendingState {

    @Override
    public String insertCoin(VendingMachine machine) {
        machine.setState(new HasCoinState());
        return "Coin accepted";
    }

    @Override
    public String selectProduct(VendingMachine machine) {
        return "Insert a coin first";
    }
}
