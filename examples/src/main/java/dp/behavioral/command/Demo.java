package dp.behavioral.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.command.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: direct calls, no undo ===");
        BeforeEditor before = new BeforeEditor();
        before.append("Hello world");
        before.deleteLast(6);
        System.out.println("  text: \"" + before.getText() + "\"   <-- \" world\" is gone, no way back");

        System.out.println();
        System.out.println("=== AFTER: Command + History ===");
        TextEditor editor = new TextEditor();
        History history = new History();
        history.run(new AppendCommand(editor, "Hello world"));
        System.out.println("  after append       : \"" + editor.getText() + "\"");
        history.run(new DeleteLastCommand(editor, 6));
        System.out.println("  after delete 6     : \"" + editor.getText() + "\"");
        history.undo();
        System.out.println("  after undo         : \"" + editor.getText() + "\"   <-- delete reversed");
        history.undo();
        System.out.println("  after undo again   : \"" + editor.getText() + "\"");
        history.redo();
        System.out.println("  after redo         : \"" + editor.getText() + "\"");

        System.out.println();
        System.out.println("=== MODERN JAVA: lambdas and Runnable ===");
        history.run(new LambdaCommand(() -> editor.append("!"), () -> editor.deleteLast(1)));
        System.out.println("  lambda command     : \"" + editor.getText() + "\"");
        history.undo();
        System.out.println("  undo lambda command: \"" + editor.getText() + "\"");

        List<Runnable> queue = new ArrayList<>();
        queue.add(() -> System.out.println("  queued job 1 runs later"));
        queue.add(() -> System.out.println("  queued job 2 runs later   <-- Runnable = fire-and-forget command"));
        queue.forEach(Runnable::run);
    }
}
