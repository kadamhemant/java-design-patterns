package dp.behavioral.interpreter;

import java.util.Map;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.interpreter.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        Map<String, Boolean> ctx = Map.of("admin", false, "member", true, "banned", false);

        System.out.println("=== BEFORE: string hacking ===");
        System.out.println("  member AND NOT banned -> " + BeforeEvaluator.evaluate("member AND NOT banned", ctx)
                + "   <-- wrong: NOT is not understood");
        System.out.println("  admin OR member       -> " + BeforeEvaluator.evaluate("admin OR member", ctx)
                + "   <-- wrong: OR is not understood");

        System.out.println();
        System.out.println("=== AFTER: Interpreter (grammar as classes) ===");
        // access = admin OR (member AND NOT banned)
        Expression access = new Or(
                new Variable("admin"),
                new And(new Variable("member"), new Not(new Variable("banned"))));
        System.out.println("  admin OR (member AND NOT banned) -> " + access.interpret(ctx));
        System.out.println("  same rule, banned member         -> "
                + access.interpret(Map.of("admin", false, "member", true, "banned", true)));

        System.out.println();
        System.out.println("=== MODERN JAVA: sealed records + parser ===");
        ModernExpr.Expr tree = ModernExpr.parse("admin OR (member AND NOT banned)");
        System.out.println("  parsed: " + tree);
        System.out.println("  result: " + ModernExpr.eval(tree, ctx) + "   <-- text in, boolean out");
    }
}
