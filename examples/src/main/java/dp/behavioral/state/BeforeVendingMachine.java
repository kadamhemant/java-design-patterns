package dp.behavioral.state;

/**
 * BEFORE: the problem.
 *
 * The machine's behavior depends on its state, so every method is a chain of if/else on
 * a status string. Each new state (say "Maintenance") forces edits to every method, and
 * it is easy to forget one combination.
 */
public class BeforeVendingMachine {

    private String state = "IDLE";   // IDLE, HAS_COIN, SOLD_OUT
    private int stock;

    public BeforeVendingMachine(int stock) {
        this.stock = stock;
        if (stock == 0) state = "SOLD_OUT";
    }

    public String insertCoin() {
        if (state.equals("IDLE")) {
            state = "HAS_COIN";
            return "Coin accepted";
        } else if (state.equals("HAS_COIN")) {
            return "Coin already inserted";
        } else {
            return "Sold out, coin returned";
        }
    }

    public String selectProduct() {
        if (state.equals("IDLE")) {
            return "Insert a coin first";
        } else if (state.equals("HAS_COIN")) {
            stock--;
            state = stock > 0 ? "IDLE" : "SOLD_OUT";
            return "Enjoy your snack";
        } else {
            return "Sold out";
        }
    }
}
