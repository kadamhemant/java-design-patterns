package dp.structural.flyweight;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Client: plants a forest the heavy way and the flyweight way, and counts
 * the memory held by the heavy part.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.flyweight.Demo}
 */
public class Demo {

    private static final int TREES = 10_000;
    private static final String[][] SPECIES = {{"Oak", "green"}, {"Pine", "dark green"}, {"Birch", "white"}};

    public static void main(String[] args) {
        System.out.println("=== BEFORE: every tree has its own texture ===");
        Random random = new Random(42);
        List<BeforeTree> heavy = new ArrayList<>();
        long heavyBytes = 0;
        for (int i = 0; i < TREES; i++) {
            String[] s = SPECIES[random.nextInt(SPECIES.length)];
            BeforeTree t = new BeforeTree(random.nextInt(1000), random.nextInt(1000), s[0], s[1]);
            heavy.add(t);
            heavyBytes += t.textureBytes();
        }
        System.out.println("  trees planted:        " + heavy.size());
        System.out.println("  texture bytes held:   " + heavyBytes + "   <-- " + TREES + " copies");

        System.out.println();
        System.out.println("=== AFTER: Flyweight, trees share TreeType objects ===");
        random = new Random(42);
        TreeFactory factory = new TreeFactory();
        List<Tree> forest = new ArrayList<>();
        for (int i = 0; i < TREES; i++) {
            String[] s = SPECIES[random.nextInt(SPECIES.length)];
            forest.add(new Tree(random.nextInt(1000), random.nextInt(1000), factory.get(s[0], s[1])));
        }
        System.out.println("  trees planted:        " + forest.size());
        System.out.println("  TreeType objects:     " + factory.typeCount() + "   <-- shared, not " + TREES);
        System.out.println("  texture bytes held:   " + factory.textureBytesHeld() + "   <-- same forest, a tiny fraction");
        TreeType first = forest.get(0).type();
        long sharing = forest.stream().filter(t -> t.type() == first).count();
        System.out.println("  trees sharing the " + first.species() + " object: " + sharing + "   <-- one TreeType, many Trees");
        System.out.println("  e.g. " + forest.get(0).draw());

        System.out.println();
        System.out.println("=== JDK flyweights: Integer.valueOf cache ===");
        Integer a = 127, b = 127, c = 1000, d = 1000;
        System.out.println("  127 == 127   -> " + (a == b) + "   <-- cached flyweight");
        System.out.println("  1000 == 1000 -> " + (c == d) + "  <-- outside the cache, separate objects");
    }
}
