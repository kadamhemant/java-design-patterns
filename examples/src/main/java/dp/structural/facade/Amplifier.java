package dp.structural.facade;

/** SUBSYSTEM class: audio. */
public class Amplifier {

    private boolean on;
    private int volume;

    public void on() { on = true; System.out.println("  Amplifier: on"); }
    public void off() { on = false; System.out.println("  Amplifier: off"); }
    public void setSurroundSound() { System.out.println("  Amplifier: surround sound mode"); }
    public void setVolume(int level) { volume = level; System.out.println("  Amplifier: volume " + level); }

    public boolean isOn() { return on; }
    public int volume() { return volume; }
}
