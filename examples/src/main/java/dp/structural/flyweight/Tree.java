package dp.structural.flyweight;

/**
 * CONTEXT: holds only the EXTRINSIC state (position, unique per tree) plus a
 * reference to the shared flyweight. A Tree is tiny: two ints and a pointer.
 */
public record Tree(int x, int y, TreeType type) {

    public String draw() {
        return type.draw(x, y);
    }
}
