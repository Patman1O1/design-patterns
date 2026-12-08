package design_patterns.structural.facade;

import java.util.ArrayList;
import java.util.List;

/** Subsystem class: emits instructions for a simple stack machine. */
public class StackMachineCodeGenerator implements CodeGenerator {
    private final List<String> code = new ArrayList<>();

    @Override
    public void visit(ProgramNode.Number node) { code.add("PUSH " + node.value()); }

    @Override
    public void visit(ProgramNode.BinaryOp node) {
        code.add(switch (node.operator()) {
            case '+' -> "ADD";
            case '-' -> "SUB";
            case '*' -> "MUL";
            default -> throw new IllegalStateException("Unknown operator " + node.operator());
        });
    }

    @Override
    public List<String> getCode() { return List.copyOf(code); }
}
