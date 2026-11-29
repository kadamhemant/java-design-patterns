package dp.behavioral.memento;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.memento.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: caller copies the editor's internals by hand ===");
        BeforeEditor before = new BeforeEditor();
        before.type("Hello");
        String savedText = before.text.toString();          // forgot to save the cursor!
        before.type(" world");
        before.text = new StringBuilder(savedText);
        System.out.println("  text after undo: \"" + before.text + "\", cursor: " + before.cursor
                + "   <-- cursor is past the end, state is inconsistent");

        System.out.println();
        System.out.println("=== AFTER: Memento ===");
        Editor editor = new Editor();
        History history = new History(editor);
        editor.type("Hello");
        history.backup();
        editor.type(" world");
        history.backup();
        editor.moveCursor(0);
        editor.type(">> ");
        System.out.println("  now      : \"" + editor.getText() + "\" cursor " + editor.getCursor());
        history.undo();
        System.out.println("  undo     : \"" + editor.getText() + "\" cursor " + editor.getCursor());
        history.undo();
        System.out.println("  undo     : \"" + editor.getText() + "\" cursor " + editor.getCursor()
                + "   <-- text and cursor restored together");

        System.out.println();
        System.out.println("=== MODERN JAVA: record as memento ===");
        RecordEditor r = new RecordEditor();
        r.type("draft 1");
        RecordEditor.Snapshot snap = r.save();
        r.type(" (edited)");
        System.out.println("  edited   : \"" + r.getText() + "\"");
        r.restore(snap);
        System.out.println("  restored : \"" + r.getText() + "\"   <-- snapshot " + snap);
    }
}
