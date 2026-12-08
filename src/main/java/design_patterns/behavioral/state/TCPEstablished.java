package design_patterns.behavioral.state;

/** ConcreteState (shared singleton). */
public final class TCPEstablished extends TCPState {
    public static final TCPEstablished INSTANCE = new TCPEstablished();

    private TCPEstablished() { }

    @Override
    public String transmit(TCPConnection c, String data) { return "Sent: " + data; }

    @Override
    public String close(TCPConnection c) {
        changeState(c, TCPClosed.INSTANCE);
        return "FIN sent, connection closed";
    }

    @Override
    public String name() { return "ESTABLISHED"; }
}
