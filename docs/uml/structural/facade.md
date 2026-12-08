# Facade

**Category:** Structural

> Provide a unified interface to a set of interfaces in a subsystem. Facade defines a higher-level interface that makes the subsystem easier to use.

Source: [`designpatterns.structural.facade`](../../../src/main/java/designpatterns/structural/facade)

```mermaid
classDiagram
    direction LR
    class Compiler {
        <<Facade>>
        +compile(String) List~String~
    }
    namespace subsystem {
        class Scanner {
            +scan() Token
        }
        class Token
        class Parser {
            +parse(Scanner, ProgramNodeBuilder)
        }
        class ProgramNodeBuilder {
            +newNumber(int) ProgramNode
            +newBinaryOp(char, ProgramNode, ProgramNode) ProgramNode
            +getRootNode() ProgramNode
        }
        class ProgramNode {
            <<interface>>
            +traverse(CodeGenerator)
        }
        class CodeGenerator {
            <<interface>>
            +visit(Number)
            +visit(BinaryOp)
            +getCode() List~String~
        }
        class StackMachineCodeGenerator
    }
    Compiler ..> Scanner
    Compiler ..> Parser
    Compiler ..> ProgramNodeBuilder
    Compiler ..> CodeGenerator
    Scanner ..> Token
    Parser ..> Scanner
    Parser ..> ProgramNodeBuilder
    ProgramNodeBuilder ..> ProgramNode
    ProgramNode ..> CodeGenerator
    CodeGenerator <|.. StackMachineCodeGenerator
```

Clients call Compiler.compile("1 + 2 * 3"). The scanner, parser, node builder and code generator stay available for clients that need them, but most never touch them.
