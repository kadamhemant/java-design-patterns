package dp.structural.proxy;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * REAL SUBJECT: loading from disk is expensive, and it happens in the
 * constructor, so merely creating the object already costs time and memory.
 */
public class RealImage implements Image {

    private static final AtomicInteger LOADS = new AtomicInteger();

    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        LOADS.incrementAndGet();
        System.out.println("  [RealImage] loading " + fileName + " from disk... (slow!)");
    }

    @Override
    public String display() {
        return "showing " + fileName;
    }

    /** How many images have been loaded from "disk" so far (handy for the demo and tests). */
    public static int loadCount() {
        return LOADS.get();
    }

    public static void resetLoadCount() {
        LOADS.set(0);
    }
}
