# Flyweight

**Category:** Structural

> Use sharing to support large numbers of fine-grained objects efficiently.

Source: [`designpatterns.structural.flyweight`](../../../src/main/java/designpatterns/structural/flyweight)

```mermaid
classDiagram
    direction LR
    class Glyph {
        <<interface Flyweight>>
        +draw(GlyphContext) String
    }
    class Character {
        <<ConcreteFlyweight>>
        -charCode char
        +draw(GlyphContext) String
    }
    class Row {
        <<UnsharedConcreteFlyweight>>
        -children List~Glyph~
        +insert(Glyph)
        +draw(GlyphContext) String
    }
    class GlyphFactory {
        <<FlyweightFactory>>
        -pool Map~char, Character~
        +createCharacter(char) Character
    }
    class GlyphContext {
        <<extrinsic state>>
        -fontRuns TreeMap~int, Font~
        -index int
        +getFont() Font
        +setFont(int, Font)
        +next()
    }
    class Font
    Glyph <|.. Character
    Glyph <|.. Row
    Row o-- "*" Glyph
    GlyphFactory o-- "*" Character : pool
    Glyph ..> GlyphContext
    GlyphContext o-- "*" Font
```

Each Character keeps only its code (intrinsic state) and is shared. The font, which is extrinsic state, comes from GlyphContext, stored as runs rather than per character.
