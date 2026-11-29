package dp.behavioral.interpreter;

import java.util.Map;

/** AFTER: a non-terminal expression. Interprets its children and combines the results. */
public class And implements Expression {

    private final Expression left;
    private final Expression right;

    public And(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Map<String, Boolean> context) {
        return left.interpret(context) && right.interpret(context);
    }
}
