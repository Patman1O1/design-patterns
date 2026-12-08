package design_patterns.behavioral.state;

/** ConcreteState (shared singleton). */
public final class TCPClosed extends TCPState {
    public static final TCPClosed INSTANCE = new TCPClosed();

    private TCPClosed() { }

    @Override
    public String activeOpen(TCPConnection c) {
        changeState(c, TCPEstablished.INSTANCE);
        return "SYN sent, connection established";
    }

    @Override
    public String passiveOpen(TCPConnection c) {
        changeState(c, TCPListen.INSTANCE);
        return "Listening";
    }

    @Override
    public String name() { return "CLOSED"; }
}
