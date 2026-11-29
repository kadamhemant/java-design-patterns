package dp.behavioral.memento;

/**
 * AFTER: the Originator.
 *
 * Creates a snapshot of its own state with {@link #save()} and restores itself from one
 * with {@link #restore}. The snapshot type is an opaque marker interface, so outsiders
 * can hold a memento but cannot read or change what is inside it.
 */
public class Editor {

    /** Opaque to everyone except the Editor: the "narrow" interface for the caretaker. */
    public interface Memento {}

    private StringBuilder text = new StringBuilder();
    private int cursor = 0;

    public void type(String s) {
        text.insert(cursor, s);
        cursor += s.length();
    }

    public void moveCursor(int position) {
        cursor = Math.max(0, Math.min(position, text.length()));
    }

    public String getText() {
        return text.toString();
    }

    public int getCursor() {
        return cursor;
    }

    public Memento save() {
        return new Snapshot(text.toString(), cursor);
    }

    public void restore(Memento memento) {
        Snapshot s = (Snapshot) memento;
        this.text = new StringBuilder(s.text);
        this.cursor = s.cursor;
    }

    /** Private nested class: only the Editor can read the fields. */
    private static final class Snapshot implements Memento {
        private final String text;
        private final int cursor;

        private Snapshot(String text, int cursor) {
            this.text = text;
            this.cursor = cursor;
        }
    }
}
