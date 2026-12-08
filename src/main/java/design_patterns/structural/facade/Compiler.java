package design_patterns.structural.facade;

import java.util.List;

/**
 * Facade: a single, simple entry point to the compiler subsystem
 * (Scanner, Parser, ProgramNodeBuilder, ProgramNode, CodeGenerator).
 */
public class Compiler {
    public List<String> compile(String source) {
        Scanner scanner = new Scanner(source);
        ProgramNodeBuilder builder = new ProgramNodeBuilder();
        new Parser().parse(scanner, builder);

        CodeGenerator generator = new StackMachineCodeGenerator();
        builder.getRootNode().traverse(generator);
        return generator.getCode();
    }
}
