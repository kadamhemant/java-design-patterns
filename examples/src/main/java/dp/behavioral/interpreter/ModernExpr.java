package dp.behavioral.interpreter;

import java.util.Map;

/**
 * Modern Java twist: the grammar as sealed records, evaluation as one exhaustive
 * {@code switch}. The records are the syntax tree; {@link #parse} turns text such as
 * {@code "a AND (b OR NOT c)"} into that tree (precedence: NOT, then AND, then OR).
 */
public final class ModernExpr {

    private ModernExpr() {}

    public sealed interface Expr permits Var, Not, And, Or {}

    public record Var(String name) implements Expr {}

    public record Not(Expr operand) implements Expr {}

    public record And(Expr left, Expr right) implements Expr {}

    public record Or(Expr left, Expr right) implements Expr {}

    public static boolean eval(Expr expr, Map<String, Boolean> ctx) {
        return switch (expr) {
            case Var v -> ctx.getOrDefault(v.name(), false);
            case Not n -> !eval(n.operand(), ctx);
            case And a -> eval(a.left(), ctx) && eval(a.right(), ctx);
            case Or o -> eval(o.left(), ctx) || eval(o.right(), ctx);
        };
    }

    public static Expr parse(String text) {
        String[] tokens = text.replace("(", " ( ").replace(")", " ) ").trim().split("\\s+");
        Parser parser = new Parser(tokens);
        Expr result = parser.or();
        if (parser.pos != tokens.length) {
            throw new IllegalArgumentException("Unexpected token: " + tokens[parser.pos]);
        }
        return result;
    }

    /** Recursive-descent parser: one method per grammar rule. */
    private static final class Parser {
        private final String[] tokens;
        private int pos = 0;

        Parser(String[] tokens) {
            this.tokens = tokens;
        }

        Expr or() {
            Expr left = and();
            while (peek("OR")) {
                pos++;
                left = new Or(left, and());
            }
            return left;
        }

        Expr and() {
            Expr left = not();
            while (peek("AND")) {
                pos++;
                left = new And(left, not());
            }
            return left;
        }

        Expr not() {
            if (peek("NOT")) {
                pos++;
                return new Not(not());
            }
            return atom();
        }

        Expr atom() {
            if (pos >= tokens.length) throw new IllegalArgumentException("Unexpected end of input");
            String token = tokens[pos++];
            if (token.equals("(")) {
                Expr inner = or();
                if (!peek(")")) throw new IllegalArgumentException("Missing )");
                pos++;
                return inner;
            }
            return new Var(token);
        }

        private boolean peek(String token) {
            return pos < tokens.length && tokens[pos].equals(token);
        }
    }
}
