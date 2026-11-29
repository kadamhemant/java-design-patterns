package dp.behavioral.iterator;

/**
 * BEFORE: the problem.
 *
 * The collection exposes its internal array. Every client must know it is an array,
 * loop with a manual index, and respect the unused slots. Clients can also overwrite
 * entries behind the shelf's back, and switching to a List later breaks all of them.
 */
public class BeforeBookShelf {

    public String[] books = new String[10];   // internal storage is public
    public int count = 0;

    public void add(String book) {
        books[count++] = book;
    }
}
