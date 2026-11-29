package dp.structural.facade;

/**
 * BEFORE: the client orchestrates every subsystem itself.
 *
 * Eight calls in exactly the right order, and every place that starts a movie
 * has to repeat them (and remember the reverse order to shut down).
 */
public class BeforeMovieNight {

    public static void watch(Amplifier amp, Projector projector, StreamingPlayer player, Lights lights, String movie) {
        lights.dim(10);
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setSurroundSound();
        amp.setVolume(7);
        player.on();
        player.play(movie);
    }
}
