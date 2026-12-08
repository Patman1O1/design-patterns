package design_patterns.behavioral.state;

/** Context: delegates state-specific requests to its current TCPState. */
public class TCPConnection {
    private TCPState state = TCPClosed.INSTANCE;

    public String activeOpen() { return state.activeOpen(this); }

    public String passiveOpen() { return state.passiveOpen(this); }

    public String close() { return state.close(this); }

    public String acknowledge() { return state.acknowledge(this); }

    public String transmit(String data) { return state.transmit(this, data); }

    public TCPState getState() { return state; }

    void changeState(TCPState state) { this.state = state; }
}
