package design_patterns.structural.facade;

/** Subsystem class: a node in the parse tree. */
public sealed interface ProgramNode permits ProgramNode.Number, ProgramNode.BinaryOp {
    void traverse(CodeGenerator generator);

    record Number(int value) implements ProgramNode {
        @Override
        public void traverse(CodeGenerator generator) { generator.visit(this); }
    }

    record BinaryOp(char operator, ProgramNode left, ProgramNode right) implements ProgramNode {
        @Override
        public void traverse(CodeGenerator generator) {
            left.traverse(generator);
            right.traverse(generator);
            generator.visit(this);
        }
    }
}
