package dp.behavioral.interpreter;

import java.util.Map;

/**
 * BEFORE: the problem.
 *
 * A string-hacking evaluator that "supports" only {@code a AND b}. OR, NOT and
 * parentheses each need new special cases, and the logic for the language is smeared
 * through one method with no structure to extend.
 */
public class BeforeEvaluator {

    public static boolean evaluate(String expression, Map<String, Boolean> vars) {
        if (expression.contains(" AND ")) {
            String[] parts = expression.split(" AND ");
            return vars.getOrDefault(parts[0].trim(), false) && vars.getOrDefault(parts[1].trim(), false);
        }
        return vars.getOrDefault(expression.trim(), false);   // "a OR b" is treated as a variable name!
    }
}
