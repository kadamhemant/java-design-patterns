package dp.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * BEFORE: the problem.
 *
 * Cloning with {@code Object.clone()} (the "obvious" way in Java) makes a SHALLOW copy:
 * the new document gets its own fields, but those fields still point at the same
 * {@code tags} list and the same {@code Style} object. Edit the copy and the original
 * changes too. Every caller must remember to patch this up by hand.
 */
public class NaiveDocument implements Cloneable {

    private final String title;
    private final List<String> tags = new ArrayList<>();
    private final Style style;

    public NaiveDocument(String title, Style style) {
        this.title = title;
        this.style = style;
    }

    public List<String> tags() {
        return tags;
    }

    public Style style() {
        return style;
    }

    @Override
    public NaiveDocument clone() {
        try {
            return (NaiveDocument) super.clone(); // shallow: shares tags and style
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return title + " tags=" + tags + " style=" + style;
    }
}
