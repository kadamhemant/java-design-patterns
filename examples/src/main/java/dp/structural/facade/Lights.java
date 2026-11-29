package dp.structural.facade;

/** SUBSYSTEM class: room lights, 0 (dark) to 100 (full). */
public class Lights {

    private int level = 100;

    public void dim(int level) { this.level = level; System.out.println("  Lights: dimmed to " + level + "%"); }

    public int level() { return level; }
}
