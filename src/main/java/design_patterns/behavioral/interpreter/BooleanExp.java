package design_patterns.behavioral.interpreter;

/** AbstractExpression: every node in the abstract syntax tree implements interpret. */
public interface BooleanExp {
    boolean evaluate(Context context);

    /** Returns a copy of this expression with {@code name} replaced by {@code exp}. */
    BooleanExp replace(String name, BooleanExp exp);

    BooleanExp copy();
}
