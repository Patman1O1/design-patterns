package design_patterns.behavioral.state;

/** ConcreteState (shared singleton). */
public final class TCPListen extends TCPState {
    public static final TCPListen INSTANCE = new TCPListen();

    private TCPListen() { }

    @Override
    public String acknowledge(TCPConnection c) {
        changeState(c, TCPEstablished.INSTANCE);
        return "SYN, ACK sent, connection established";
    }

    @Override
    public String close(TCPConnection c) {
        changeState(c, TCPClosed.INSTANCE);
        return "Stopped listening";
    }

    @Override
    public String name() { return "LISTEN"; }
}
