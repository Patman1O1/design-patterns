package design_patterns.structural.facade;

import java.util.List;

/** Subsystem class: generates code by visiting parse-tree nodes. */
public interface CodeGenerator {
    void visit(ProgramNode.Number node);

    void visit(ProgramNode.BinaryOp node);

    List<String> getCode();
}
