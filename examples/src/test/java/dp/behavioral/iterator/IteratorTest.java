package dp.behavioral.iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class IteratorTest {

    private final Playlist playlist = new Playlist().add("A").add("B").add("C");

    @Test
    void forEachVisitsAllElementsInOrder() {
        List<String> seen = new ArrayList<>();
        for (String s : playlist) seen.add(s);
        assertEquals(List.of("A", "B", "C"), seen);
    }

    @Test
    void reversedTraversalWalksBackwards() {
        List<String> seen = new ArrayList<>();
        playlist.reversed().forEach(seen::add);
        assertEquals(List.of("C", "B", "A"), seen);
    }

    @Test
    void iteratorsAreIndependent() {
        Iterator<String> one = playlist.iterator();
        Iterator<String> two = playlist.iterator();
        one.next();
        one.next();
        assertEquals("C", one.next());
        assertEquals("A", two.next());
    }

    @Test
    void exhaustedIteratorThrows() {
        Iterator<String> it = new Playlist().iterator();
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void iterableConvertsToStream() {
        assertEquals(List.of("A", "C"),
                PlaylistStreams.stream(playlist).filter(s -> !s.equals("B")).toList());
    }
}
