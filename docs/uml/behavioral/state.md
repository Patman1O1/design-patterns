# State

**Category:** Behavioral

> Allow an object to alter its behavior when its internal state changes. The object will appear to change its class.

Source: [`designpatterns.behavioral.state`](../../../src/main/java/designpatterns/behavioral/state)

```mermaid
classDiagram
    direction LR
    class TCPConnection {
        <<Context>>
        -state TCPState
        +activeOpen() String
        +passiveOpen() String
        +close() String
        +acknowledge() String
        +transmit(String) String
    }
    class TCPState {
        <<abstract>>
        +activeOpen(TCPConnection) String
        +passiveOpen(TCPConnection) String
        +close(TCPConnection) String
        +acknowledge(TCPConnection) String
        +transmit(TCPConnection, String) String
        #changeState(TCPConnection, TCPState)
    }
    class TCPClosed {
        +INSTANCE$ TCPClosed
    }
    class TCPListen {
        +INSTANCE$ TCPListen
    }
    class TCPEstablished {
        +INSTANCE$ TCPEstablished
    }
    TCPConnection o-- TCPState : state
    TCPState <|-- TCPClosed
    TCPState <|-- TCPListen
    TCPState <|-- TCPEstablished
```

State objects carry no per-connection data, so each is a shared singleton, as the book suggests. Transitions: CLOSED to LISTEN to ESTABLISHED to CLOSED.
