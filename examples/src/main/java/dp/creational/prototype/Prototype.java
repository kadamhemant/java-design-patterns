package dp.creational.prototype;

/**
 * AFTER (Prototype): the contract for "I can produce an independent copy of myself".
 *
 * Unlike {@code Cloneable}, this is an ordinary interface with a typed, public method,
 * so callers need no casts and no exception handling.
 */
public interface Prototype<T> {

    /** Returns a deep copy: changing the copy never affects the original. */
    T copy();
}
