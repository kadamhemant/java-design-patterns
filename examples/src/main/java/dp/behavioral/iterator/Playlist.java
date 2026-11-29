package dp.behavioral.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * AFTER: an Aggregate that implements {@link Iterable}.
 *
 * The storage stays private. {@link #iterator()} hands out a separate object that knows
 * how to walk the songs, so several traversals can run at once and the Playlist can
 * change its internals freely. Implementing Iterable also unlocks the for-each loop.
 */
public class Playlist implements Iterable<String> {

    private final List<String> songs = new ArrayList<>();

    public Playlist add(String song) {
        songs.add(song);
        return this;
    }

    /** Forward traversal: the default one used by for-each. */
    @Override
    public Iterator<String> iterator() {
        return new Iterator<>() {
            private int next = 0;

            @Override
            public boolean hasNext() {
                return next < songs.size();
            }

            @Override
            public String next() {
                if (!hasNext()) throw new NoSuchElementException();
                return songs.get(next++);
            }
        };
    }

    /** A second traversal strategy over the same data. */
    public Iterable<String> reversed() {
        return () -> new Iterator<>() {
            private int next = songs.size() - 1;

            @Override
            public boolean hasNext() {
                return next >= 0;
            }

            @Override
            public String next() {
                if (!hasNext()) throw new NoSuchElementException();
                return songs.get(next--);
            }
        };
    }
}
