package dp.behavioral.command;

/** AFTER: the Receiver. It knows how to do the real work, but not about undo or history. */
public class TextEditor {

    private final StringBuilder text = new StringBuilder();

    public void append(String s) {
        text.append(s);
    }

    /** Removes up to n characters from the end and returns what was removed. */
    public String deleteLast(int n) {
        int start = Math.max(0, text.length() - n);
        String removed = text.substring(start);
        text.setLength(start);
        return removed;
    }

    public String getText() {
        return text.toString();
    }
}
