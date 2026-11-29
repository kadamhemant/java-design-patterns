package dp.behavioral.iterator;

import java.util.Iterator;
import java.util.stream.Collectors;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.iterator.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: client walks the raw array ===");
        BeforeBookShelf shelf = new BeforeBookShelf();
        shelf.add("Dune");
        shelf.add("Emma");
        for (int i = 0; i < shelf.count; i++) {                 // client must know the layout
            System.out.println("  " + shelf.books[i]);
        }
        shelf.books[0] = "Vandalized";
        System.out.println("  first book is now: " + shelf.books[0] + "   <-- storage exposed and mutable");

        System.out.println();
        System.out.println("=== AFTER: Playlist implements Iterable ===");
        Playlist playlist = new Playlist().add("Song A").add("Song B").add("Song C");
        for (String song : playlist) {
            System.out.println("  forward : " + song);
        }
        for (String song : playlist.reversed()) {
            System.out.println("  reversed: " + song);
        }
        Iterator<String> one = playlist.iterator();
        Iterator<String> two = playlist.iterator();
        one.next();
        one.next();
        System.out.println("  two independent cursors: " + one.next() + " / " + two.next() + "   <-- separate state");

        System.out.println();
        System.out.println("=== MODERN JAVA: Iterable to Stream ===");
        String result = PlaylistStreams.stream(playlist)
                .filter(s -> !s.endsWith("B"))
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));
        System.out.println("  " + result);
    }
}
