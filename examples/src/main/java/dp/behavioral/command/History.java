package dp.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * AFTER: the Invoker.
 *
 * Runs commands and keeps two stacks, which gives undo and redo for free. It works with
 * any {@link Command} and never looks inside one.
 */
public class History {

    private final Deque<Command> undoStack = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();

    public void run(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();          // a new action invalidates the redo branch
    }

    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
        return true;
    }

    public boolean redo() {
        if (redoStack.isEmpty()) return false;
        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        return true;
    }
}
