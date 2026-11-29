package dp.structural.facade;

/** SUBSYSTEM class: video. */
public class Projector {

    private boolean on;

    public void on() { on = true; System.out.println("  Projector: on"); }
    public void off() { on = false; System.out.println("  Projector: off"); }
    public void wideScreenMode() { System.out.println("  Projector: widescreen 16:9"); }

    public boolean isOn() { return on; }
}
