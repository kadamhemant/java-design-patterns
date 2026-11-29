package dp.behavioral.interpreter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class InterpreterTest {

    private static Expression access() {
        return new Or(new Variable("admin"),
                new And(new Variable("member"), new Not(new Variable("banned"))));
    }

    @Test
    void treeOfExpressionObjectsEvaluatesTheGrammar() {
        assertTrue(access().interpret(Map.of("member", true)));
        assertTrue(access().interpret(Map.of("admin", true, "banned", true)));
        assertFalse(access().interpret(Map.of("member", true, "banned", true)));
        assertFalse(access().interpret(Map.of()));
    }

    @Test
    void parserBuildsTheSameMeaningAsTheHandBuiltTree() {
        ModernExpr.Expr parsed = ModernExpr.parse("admin OR (member AND NOT banned)");
        for (boolean admin : new boolean[] {false, true}) {
            for (boolean member : new boolean[] {false, true}) {
                for (boolean banned : new boolean[] {false, true}) {
                    Map<String, Boolean> ctx = Map.of("admin", admin, "member", member, "banned", banned);
                    assertEquals(access().interpret(ctx), ModernExpr.eval(parsed, ctx));
                }
            }
        }
    }

    @Test
    void parserRespectsPrecedence() {
        // a OR b AND c  ==  a OR (b AND c)
        assertEquals(new ModernExpr.Or(new ModernExpr.Var("a"),
                        new ModernExpr.And(new ModernExpr.Var("b"), new ModernExpr.Var("c"))),
                ModernExpr.parse("a OR b AND c"));
        assertEquals(new ModernExpr.Not(new ModernExpr.Not(new ModernExpr.Var("x"))), ModernExpr.parse("NOT NOT x"));
    }

    @Test
    void malformedInputIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ModernExpr.parse("(a AND b"));
        assertThrows(IllegalArgumentException.class, () -> ModernExpr.parse("a AND"));
        assertThrows(IllegalArgumentException.class, () -> ModernExpr.parse("a b"));
    }
}
