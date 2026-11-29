package dp.behavioral.memento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class MementoTest {

    @Test
    void restoreBringsBackTextAndCursor() {
        Editor editor = new Editor();
        editor.type("Hello");
        Editor.Memento saved = editor.save();
        editor.moveCursor(0);
        editor.type("XX");

        editor.restore(saved);

        assertEquals("Hello", editor.getText());
        assertEquals(5, editor.getCursor());
    }

    @Test
    void snapshotIsIndependentOfLaterChanges() {
        Editor editor = new Editor();
        editor.type("a");
        Editor.Memento saved = editor.save();
        editor.type("bcd");
        editor.restore(saved);
        assertEquals("a", editor.getText());
        editor.type("!");
        editor.restore(saved);                 // the same memento can be restored again
        assertEquals("a", editor.getText());
    }

    @Test
    void historyUndoesStepByStep() {
        Editor editor = new Editor();
        History history = new History(editor);
        editor.type("one");
        history.backup();
        editor.type(" two");
        history.backup();
        editor.type(" three");

        history.undo();
        assertEquals("one two", editor.getText());
        history.undo();
        assertEquals("one", editor.getText());
        assertFalse(history.undo());
    }

    @Test
    void recordSnapshotsAreImmutableValues() {
        RecordEditor editor = new RecordEditor();
        editor.type("abc");
        RecordEditor.Snapshot snap = editor.save();
        editor.type("def");
        assertEquals(new RecordEditor.Snapshot("abc", 3), snap);
        editor.restore(snap);
        assertEquals("abc", editor.getText());
    }
}
