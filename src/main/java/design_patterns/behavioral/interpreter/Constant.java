package design_patterns.behavioral.interpreter;

/** TerminalExpression: true or false. */
public record Constant(boolean value) implements BooleanExp {
    @Override
    public boolean evaluate(Context context) { return value; }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) { return copy(); }

    @Override
    public BooleanExp copy() { return new Constant(value); }

    @Override
    public String toString() { return Boolean.toString(value); }
}
