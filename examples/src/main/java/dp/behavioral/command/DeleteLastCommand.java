package dp.behavioral.command;

/** AFTER: a concrete command that stores the deleted text so undo can restore it. */
public class DeleteLastCommand implements Command {

    private final TextEditor editor;
    private final int count;
    private String removed = "";

    public DeleteLastCommand(TextEditor editor, int count) {
        this.editor = editor;
        this.count = count;
    }

    @Override
    public void execute() {
        removed = editor.deleteLast(count);
    }

    @Override
    public void undo() {
        editor.append(removed);
    }
}
