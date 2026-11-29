package dp.behavioral.memento;

/**
 * BEFORE: the problem.
 *
 * To support undo, the editor makes its internal state public so outsiders can copy it.
 * That breaks encapsulation, and the copying is done by hand at every call site: it is
 * easy to save the text and forget the cursor, as the Demo shows.
 */
public class BeforeEditor {

    public StringBuilder text = new StringBuilder();   // internals exposed
    public int cursor = 0;

    public void type(String s) {
        text.insert(cursor, s);
        cursor += s.length();
    }
}
