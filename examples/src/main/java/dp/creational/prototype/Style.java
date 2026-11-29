package dp.creational.prototype;

/**
 * Helper for the Prototype example: a small MUTABLE object nested inside a document.
 *
 * Mutable nested objects are exactly what makes shallow vs deep copies matter.
 * The copy constructor builds an independent duplicate.
 */
public class Style {

    private String font;
    private int size;

    public Style(String font, int size) {
        this.font = font;
        this.size = size;
    }

    /** Copy constructor: a new, independent Style with the same values. */
    public Style(Style other) {
        this(other.font, other.size);
    }

    public String font() {
        return font;
    }

    public int size() {
        return size;
    }

    public void setFont(String font) {
        this.font = font;
    }

    @Override
    public String toString() {
        return font + "/" + size + "pt";
    }
}
