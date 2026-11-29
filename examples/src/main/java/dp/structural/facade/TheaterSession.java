package dp.structural.facade;

/**
 * Modern Java twist: make the facade {@link AutoCloseable}, so
 * try-with-resources guarantees the theater shuts down, even when something
 * throws halfway through the movie.
 */
public class TheaterSession implements AutoCloseable {

    private final HomeTheaterFacade theater;

    public TheaterSession(HomeTheaterFacade theater, String movie) {
        this.theater = theater;
        theater.watchMovie(movie);
    }

    @Override
    public void close() {
        theater.endMovie();
    }
}
