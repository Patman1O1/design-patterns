# Proxy

**Category:** Structural

> Provide a surrogate or placeholder for another object to control access to it.

Source: [`designpatterns.structural.proxy`](../../../src/main/java/designpatterns/structural/proxy)

```mermaid
classDiagram
    direction LR
    class TextDocument {
        <<Client>>
        +insert(Graphic)
        +totalHeight() int
        +render() List~String~
    }
    class Graphic {
        <<interface Subject>>
        +draw() String
        +getExtent() int[]
    }
    class Image {
        <<RealSubject>>
        -fileName String
        +draw() String
        +getExtent() int[]
    }
    class ImageProxy {
        <<Proxy>>
        -fileName String
        -extent int[]
        -image Image
        +draw() String
        +getExtent() int[]
        +isLoaded() boolean
    }
    TextDocument o-- "*" Graphic
    Graphic <|.. Image
    Graphic <|.. ImageProxy
    ImageProxy --> Image : realSubject (lazy)
```

A virtual proxy: the document can lay out using the cached extent, and the expensive Image is only created the first time it is drawn.
