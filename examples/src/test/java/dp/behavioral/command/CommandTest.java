package dp.behavioral.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommandTest {

    @Test
    void undoRestoresPreviousState() {
        TextEditor editor = new TextEditor();
        History history = new History();
        history.run(new AppendCommand(editor, "Hello world"));
        history.run(new DeleteLastCommand(editor, 6));
        assertEquals("Hello", editor.getText());

        history.undo();
        assertEquals("Hello world", editor.getText());
        history.undo();
        assertEquals("", editor.getText());
    }

    @Test
    void redoReappliesUndoneCommands() {
        TextEditor editor = new TextEditor();
        History history = new History();
        history.run(new AppendCommand(editor, "abc"));
        history.undo();
        assertTrue(history.redo());
        assertEquals("abc", editor.getText());
    }

    @Test
    void newCommandClearsRedoStack() {
        TextEditor editor = new TextEditor();
        History history = new History();
        history.run(new AppendCommand(editor, "a"));
        history.undo();
        history.run(new AppendCommand(editor, "b"));
        assertFalse(history.redo());
        assertEquals("b", editor.getText());
    }

    @Test
    void undoOnEmptyHistoryIsHarmless() {
        assertFalse(new History().undo());
    }

    @Test
    void lambdaCommandsWorkLikeClasses() {
        TextEditor editor = new TextEditor();
        History history = new History();
        history.run(new LambdaCommand(() -> editor.append("x"), () -> editor.deleteLast(1)));
        assertEquals("x", editor.getText());
        history.undo();
        assertEquals("", editor.getText());
    }
}
