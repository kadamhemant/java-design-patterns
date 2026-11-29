package dp.creational.prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * AFTER (Concrete Prototype): a document that copies itself deeply.
 *
 * The public constructor simulates an expensive step (loading a template). The private
 * copy constructor skips it and duplicates every mutable part, so a copy is cheap and
 * fully independent.
 */
public class Document implements Prototype<Document> {

    private String title;
    private final List<String> tags = new ArrayList<>();
    private final Style style;

    public Document(String title, Style style) {
        System.out.println("  [Document] loading template from disk... (slow)");
        this.title = title;
        this.style = style;
    }

    /** Copy constructor: deep, because it clones the list and the nested Style. */
    private Document(Document other) {
        this.title = other.title;
        this.tags.addAll(other.tags);
        this.style = new Style(other.style);
    }

    @Override
    public Document copy() {
        return new Document(this);
    }

    public String title() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void addTag(String tag) {
        tags.add(tag);
    }

    public List<String> tags() {
        return Collections.unmodifiableList(tags);
    }

    public Style style() {
        return style;
    }

    @Override
    public String toString() {
        return title + " tags=" + tags + " style=" + style;
    }
}
