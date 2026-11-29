package dp.behavioral.iterator;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Modern Java twist: anything {@link Iterable} can become a {@link Stream}. The default
 * {@code Iterable.spliterator()} wraps your iterator, so filter/map/collect work on
 * your own collection without extra code in the collection.
 */
public final class PlaylistStreams {

    private PlaylistStreams() {}

    public static Stream<String> stream(Iterable<String> songs) {
        return StreamSupport.stream(songs.spliterator(), false);
    }
}
