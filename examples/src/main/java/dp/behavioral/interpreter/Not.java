package dp.behavioral.interpreter;

import java.util.Map;

/** AFTER: a non-terminal expression with one child. */
public class Not implements Expression {

    private final Expression operand;

    public Not(Expression operand) {
        this.operand = operand;
    }

    @Override
    public boolean interpret(Map<String, Boolean> context) {
        return !operand.interpret(context);
    }
}
