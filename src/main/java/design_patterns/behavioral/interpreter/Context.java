package design_patterns.behavioral.interpreter;

import java.util.HashMap;
import java.util.Map;

/** Context: global information (variable bindings) for the interpreter. */
public class Context {
    private final Map<String, Boolean> values = new HashMap<>();

    public boolean lookup(String name) {
        Boolean value = values.get(name);
        if (value == null) {
            throw new IllegalStateException("Unbound variable " + name);
        }
        return value;
    }

    public void assign(VariableExp variable, boolean value) { values.put(variable.getName(), value); }
}
