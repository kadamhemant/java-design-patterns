package dp.behavioral.state;

/**
 * Modern Java twist: when states carry no extra data, an enum with constant-specific
 * method bodies is a compact State pattern. Each constant says which transitions are
 * legal; anything else falls through to the default and throws.
 * (A sealed interface plus records works the same way when states hold data.)
 */
public enum OrderStatus {

    NEW {
        @Override public OrderStatus pay() { return PAID; }
        @Override public OrderStatus cancel() { return CANCELLED; }
    },
    PAID {
        @Override public OrderStatus ship() { return SHIPPED; }
        @Override public OrderStatus cancel() { return CANCELLED; }
    },
    SHIPPED {
        @Override public OrderStatus deliver() { return DELIVERED; }
    },
    DELIVERED,
    CANCELLED;

    public OrderStatus pay() { throw illegal("pay"); }
    public OrderStatus ship() { throw illegal("ship"); }
    public OrderStatus deliver() { throw illegal("deliver"); }
    public OrderStatus cancel() { throw illegal("cancel"); }

    private IllegalStateException illegal(String action) {
        return new IllegalStateException("Cannot " + action + " an order that is " + name());
    }
}
