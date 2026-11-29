package dp.behavioral.command;

/**
 * BEFORE: the problem.
 *
 * Buttons and shortcuts call editor methods directly. An action is just a method call
 * that vanishes after it runs, so there is nothing to undo, redo, queue or log.
 * To add undo you would have to bolt bookkeeping onto every single caller.
 */
public class BeforeEditor {

    private final StringBuilder text = new StringBuilder();

    public void append(String s) {
        text.append(s);
    }

    public void deleteLast(int n) {
        text.setLength(Math.max(0, text.length() - n));   // deleted characters are gone forever
    }

    public String getText() {
        return text.toString();
    }
}
