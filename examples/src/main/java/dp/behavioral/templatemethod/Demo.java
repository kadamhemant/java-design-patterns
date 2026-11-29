package dp.behavioral.templatemethod;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.templatemethod.Demo}
 */
public class Demo {

    private static final String CSV = "name,city\nAda, London\nLin, Beijing\nbroken-row\n";
    private static final String PIPE = "ada|London\nlin|Beijing\n\nbroken-row";

    public static void main(String[] args) {
        System.out.println("=== BEFORE: two copies of the same skeleton ===");
        System.out.println("  " + new BeforeImporters.Csv().importFrom(CSV));
        System.out.println("  " + new BeforeImporters.Pipe().importFrom(PIPE) + "   <-- same loop, copy-pasted");

        System.out.println();
        System.out.println("=== AFTER: Template Method ===");
        System.out.println("  CSV : " + new CsvImporter().importFrom(CSV));
        System.out.println("  Pipe: " + new PipeImporter().importFrom(PIPE) + "   <-- format hook overridden");

        System.out.println();
        System.out.println("=== MODERN JAVA: one varying step as a lambda ===");
        DataImporter semicolon = new LambdaImporter(line -> line.split(";"));
        System.out.println("  " + semicolon.importFrom("Ada;London\nLin;Beijing") + "   <-- no subclass needed");
    }
}
