package dp.structural.facade;

/**
 * Client: compares driving the subsystems by hand with using the facade.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.facade.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: client drives 4 subsystems by hand ===");
        BeforeMovieNight.watch(new Amplifier(), new Projector(), new StreamingPlayer(), new Lights(), "Inception");
        System.out.println("  <-- 8 calls, in the right order, copy-pasted wherever a movie starts");

        System.out.println();
        System.out.println("=== AFTER: Facade, one call ===");
        HomeTheaterFacade theater = new HomeTheaterFacade(new Amplifier(), new Projector(), new StreamingPlayer(), new Lights());
        theater.watchMovie("Inception");
        theater.endMovie();

        System.out.println();
        System.out.println("=== MODERN JAVA: AutoCloseable facade session ===");
        try (TheaterSession session = new TheaterSession(theater, "Interstellar")) {
            System.out.println("  ...enjoying the movie...");
        } // close() shuts everything down, even if an exception was thrown
        System.out.println("  <-- endMovie() ran automatically");
    }
}
