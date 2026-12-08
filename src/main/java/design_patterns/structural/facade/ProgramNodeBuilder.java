package design_patterns.structural.facade;

/** Subsystem class: builds parse-tree nodes for the Parser. */
public class ProgramNodeBuilder {
    private ProgramNode root;

    public ProgramNode newNumber(int value) { return new ProgramNode.Number(value); }

    public ProgramNode newBinaryOp(char op, ProgramNode left, ProgramNode right) {
        return new ProgramNode.BinaryOp(op, left, right);
    }

    public void setRootNode(ProgramNode node) { this.root = node; }

    public ProgramNode getRootNode() { return root; }
}
