package dp.behavioral.interpreter;

import java.util.Map;

/**
 * AFTER: the AbstractExpression.
 *
 * Each rule of the grammar becomes a class. An expression is a tree of these objects and
 * evaluating the tree is the "interpretation".
 */
public interface Expression {

    boolean interpret(Map<String, Boolean> context);
}
