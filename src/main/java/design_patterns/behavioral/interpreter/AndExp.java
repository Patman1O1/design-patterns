package design_patterns.behavioral.interpreter;

/** NonterminalExpression: logical AND. */
public record AndExp(BooleanExp left, BooleanExp right) implements BooleanExp {
    @Override
    public boolean evaluate(Context context) { return left.evaluate(context) && right.evaluate(context); }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) {
        return new AndExp(left.replace(name, exp), right.replace(name, exp));
    }

    @Override
    public BooleanExp copy() { return new AndExp(left.copy(), right.copy()); }

    @Override
    public String toString() { return "(" + left + " and " + right + ")"; }
}
