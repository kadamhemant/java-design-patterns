package dp.structural.facade;

/**
 * AFTER: the FACADE. One simple, high-level API over a bunch of subsystem
 * classes. The subsystems are still public, so power users can bypass the
 * facade when they need fine control.
 */
public class HomeTheaterFacade {

    private final Amplifier amp;
    private final Projector projector;
    private final StreamingPlayer player;
    private final Lights lights;

    public HomeTheaterFacade(Amplifier amp, Projector projector, StreamingPlayer player, Lights lights) {
        this.amp = amp;
        this.projector = projector;
        this.player = player;
        this.lights = lights;
    }

    public void watchMovie(String movie) {
        System.out.println("  [Facade] Get ready to watch \"" + movie + "\"...");
        lights.dim(10);
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setSurroundSound();
        amp.setVolume(7);
        player.on();
        player.play(movie);
    }

    public void endMovie() {
        System.out.println("  [Facade] Shutting the theater down...");
        player.stop();
        player.off();
        amp.off();
        projector.off();
        lights.dim(100);
    }
}
