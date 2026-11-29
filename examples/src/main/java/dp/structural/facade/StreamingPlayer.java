package dp.structural.facade;

/** SUBSYSTEM class: the media source. */
public class StreamingPlayer {

    private String playing;

    public void on() { System.out.println("  Player: on"); }
    public void play(String movie) { playing = movie; System.out.println("  Player: playing \"" + movie + "\""); }
    public void stop() { playing = null; System.out.println("  Player: stopped"); }
    public void off() { System.out.println("  Player: off"); }

    public String nowPlaying() { return playing; }
}
