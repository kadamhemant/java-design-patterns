package dp.behavioral.interpreter;

import java.util.Map;

/** AFTER: a terminal expression. Looks its value up in the context. */
public class Variable implements Expression {

    private final String name;

    public Variable(String name) {
        this.name = name;
    }

    @Override
    public boolean interpret(Map<String, Boolean> context) {
        return context.getOrDefault(name, false);
    }
}
