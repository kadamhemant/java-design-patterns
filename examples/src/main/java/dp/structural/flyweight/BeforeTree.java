package dp.structural.flyweight;

/**
 * BEFORE: every tree owns a full copy of its species data, including a
 * heavy texture. 10,000 oaks means 10,000 identical textures in memory.
 */
public class BeforeTree {

    public static final int TEXTURE_BYTES = 2048;

    private final int x;
    private final int y;
    private final String species;
    private final String color;
    private final byte[] texture = new byte[TEXTURE_BYTES]; // duplicated per tree!

    public BeforeTree(int x, int y, String species, String color) {
        this.x = x;
        this.y = y;
        this.species = species;
        this.color = color;
    }

    public int textureBytes() {
        return texture.length;
    }

    public String describe() {
        return species + " (" + color + ") at " + x + "," + y;
    }
}
