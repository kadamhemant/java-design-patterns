package dp.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.List;

/**
 * AFTER: the abstract class holding the Template Method.
 *
 * {@link #importFrom} is {@code final}: it fixes the order of the steps. Subclasses fill
 * in the one abstract step ({@link #parse}) and may override the optional hooks
 * ({@link #hasHeader}, {@link #isValid}, {@link #format}).
 */
public abstract class DataImporter {

    /** The template method: the algorithm skeleton that subclasses cannot reorder. */
    public final List<String> importFrom(String raw) {
        List<String> rows = new ArrayList<>();
        String[] lines = raw.strip().split("\n");
        for (int i = hasHeader() ? 1 : 0; i < lines.length; i++) {
            if (lines[i].isBlank()) continue;
            String[] fields = parse(lines[i]);
            if (!isValid(fields)) continue;
            rows.add(format(fields));
        }
        return rows;
    }

    /** Required step: every file format splits a line differently. */
    protected abstract String[] parse(String line);

    /** Hook with a sensible default. */
    protected boolean hasHeader() {
        return false;
    }

    /** Hook with a sensible default. */
    protected boolean isValid(String[] fields) {
        return fields.length >= 2;
    }

    /** Hook with a sensible default. */
    protected String format(String[] fields) {
        return fields[0].strip() + " -> " + fields[1].strip();
    }
}
