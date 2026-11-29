package dp.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Modern Java twist: make the data immutable and the copying problem disappears.
 *
 * A record's fields are final and {@code List.copyOf} makes the list unmodifiable, so
 * sharing is safe. "Cloning with a change" is a {@code with...} method that returns a
 * new record, which is Prototype's intent without any {@code clone()}.
 */
public record DocumentRecord(String title, List<String> tags, String font, int fontSize) {

    public DocumentRecord {
        tags = List.copyOf(tags);
    }

    public DocumentRecord withTitle(String newTitle) {
        return new DocumentRecord(newTitle, tags, font, fontSize);
    }

    public DocumentRecord withTag(String tag) {
        List<String> more = new ArrayList<>(tags);
        more.add(tag);
        return new DocumentRecord(title, more, font, fontSize);
    }
}
