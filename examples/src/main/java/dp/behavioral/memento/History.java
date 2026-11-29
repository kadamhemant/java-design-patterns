package dp.behavioral.memento;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * AFTER: the Caretaker.
 *
 * Decides <em>when</em> to save and restore, and stores the mementos, but never opens
 * them. Calling {@link #backup()} before each change gives a simple undo stack.
 */
public class History {

    private final Editor editor;
    private final Deque<Editor.Memento> snapshots = new ArrayDeque<>();

    public History(Editor editor) {
        this.editor = editor;
    }

    public void backup() {
        snapshots.push(editor.save());
    }

    public boolean undo() {
        if (snapshots.isEmpty()) return false;
        editor.restore(snapshots.pop());
        return true;
    }
}
