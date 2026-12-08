package design_patterns.behavioral.interpreter;

/** NonterminalExpression: logical NOT. */
public record NotExp(BooleanExp operand) implements BooleanExp {
    @Override
    public boolean evaluate(Context context) { return !operand.evaluate(context); }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) { return new NotExp(operand.replace(name, exp)); }

    @Override
    public BooleanExp copy() { return new NotExp(operand.copy()); }

    @Override
    public String toString() { return "not " + operand; }
}
