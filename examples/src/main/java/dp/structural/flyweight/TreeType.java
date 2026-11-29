package dp.structural.flyweight;

/**
 * FLYWEIGHT: the INTRINSIC state, which is shared and immutable: the species
 * name, color and the heavy texture. The same TreeType object is used by
 * thousands of trees.
 */
public record TreeType(String species, String color, byte[] texture) {

    public static final int TEXTURE_BYTES = 2048;

    public static TreeType create(String species, String color) {
        return new TreeType(species, color, new byte[TEXTURE_BYTES]);
    }

    public String draw(int x, int y) {
        return species + " (" + color + ") at " + x + "," + y;
    }
}
