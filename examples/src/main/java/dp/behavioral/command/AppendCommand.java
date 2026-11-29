package dp.behavioral.command;

/** AFTER: a concrete command. It remembers what it needs to reverse itself. */
public class AppendCommand implements Command {

    private final TextEditor editor;
    private final String text;

    public AppendCommand(TextEditor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void execute() {
        editor.append(text);
    }

    @Override
    public void undo() {
        editor.deleteLast(text.length());
    }
}
