package dp.behavioral.state;

/** AFTER: the State interface. One method per event the machine can receive. */
public interface VendingState {

    String insertCoin(VendingMachine machine);

    String selectProduct(VendingMachine machine);
}
