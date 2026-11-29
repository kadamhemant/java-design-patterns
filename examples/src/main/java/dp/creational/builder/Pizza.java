package dp.creational.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * AFTER (Product + Builder): an immutable Pizza assembled step by step.
 *
 * <ul>
 *   <li>The constructor is private; the only way in is {@link #builder()}.</li>
 *   <li>Each builder method names what it sets and returns {@code this} (fluent).</li>
 *   <li>{@link Builder#build()} validates once and produces a fully-formed, immutable object.</li>
 * </ul>
 */
public final class Pizza {

    private final String size;
    private final String crust;
    private final boolean extraCheese;
    private final List<String> toppings;

    private Pizza(Builder b) {
        this.size = b.size;
        this.crust = b.crust;
        this.extraCheese = b.extraCheese;
        this.toppings = List.copyOf(b.toppings); // defensive copy: later builder calls cannot change us
    }

    public static Builder builder() {
        return new Builder();
    }

    public String size() {
        return size;
    }

    public String crust() {
        return crust;
    }

    public boolean extraCheese() {
        return extraCheese;
    }

    public List<String> toppings() {
        return toppings;
    }

    @Override
    public String toString() {
        return "Pizza[" + size + ", " + crust + ", extraCheese=" + extraCheese + ", toppings=" + toppings + "]";
    }

    public static final class Builder {
        private String size;
        private String crust = "classic"; // sensible default
        private boolean extraCheese;
        private final List<String> toppings = new ArrayList<>();

        private Builder() {}

        public Builder size(String size) {
            this.size = size;
            return this;
        }

        public Builder crust(String crust) {
            this.crust = crust;
            return this;
        }

        public Builder extraCheese() {
            this.extraCheese = true;
            return this;
        }

        public Builder topping(String topping) {
            this.toppings.add(topping);
            return this;
        }

        public Pizza build() {
            if (size == null) {
                throw new IllegalStateException("size is required");
            }
            if (toppings.size() > 5) {
                throw new IllegalStateException("at most 5 toppings, got " + toppings.size());
            }
            return new Pizza(this);
        }
    }
}
