package dp.behavioral.memento;

/**
 * Modern Java twist: a {@code record} is an ideal memento. It is immutable, so a snapshot
 * can never be altered after it is taken, and it costs one line instead of a nested class.
 * Because the whole editor state is one immutable record, saving needs no defensive copy.
 * (For deep or persisted snapshots, make the record {@code Serializable} and write it to bytes.)
 */
public class RecordEditor {

    public record Snapshot(String text, int cursor) {}

    private Snapshot state = new Snapshot("", 0);

    public void type(String s) {
        String t = state.text();
        int c = state.cursor();
        state = new Snapshot(t.substring(0, c) + s + t.substring(c), c + s.length());
    }

    public Snapshot save() {
        return state;                 // immutable: safe to hand out
    }

    public void restore(Snapshot snapshot) {
        state = snapshot;
    }

    public String getText() {
        return state.text();
    }
}
