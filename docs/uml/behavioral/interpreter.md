# Interpreter

**Category:** Behavioral

> Given a language, define a representation for its grammar along with an interpreter that uses the representation to interpret sentences in the language.

Source: [`designpatterns.behavioral.interpreter`](../../../src/main/java/designpatterns/behavioral/interpreter)

```mermaid
classDiagram
    class BooleanExp {
        <<interface AbstractExpression>>
        +evaluate(Context) boolean
        +replace(String, BooleanExp) BooleanExp
        +copy() BooleanExp
    }
    class Constant {
        <<Terminal>>
        -value boolean
    }
    class VariableExp {
        <<Terminal>>
        -name String
    }
    class AndExp {
        <<Nonterminal>>
        -left BooleanExp
        -right BooleanExp
    }
    class OrExp {
        <<Nonterminal>>
        -left BooleanExp
        -right BooleanExp
    }
    class NotExp {
        <<Nonterminal>>
        -operand BooleanExp
    }
    class Context {
        +lookup(String) boolean
        +assign(VariableExp, boolean)
    }
    BooleanExp <|.. Constant
    BooleanExp <|.. VariableExp
    BooleanExp <|.. AndExp
    BooleanExp <|.. OrExp
    BooleanExp <|.. NotExp
    AndExp o-- "2" BooleanExp
    OrExp o-- "2" BooleanExp
    NotExp o-- "1" BooleanExp
    BooleanExp ..> Context
```

The book's Boolean expression grammar. Besides evaluate, replace shows that other operations can be interpreted over the same syntax tree.
