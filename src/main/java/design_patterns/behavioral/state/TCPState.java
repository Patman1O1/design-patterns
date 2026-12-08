package design_patterns.behavioral.state;

/** State: default behaviour for every request is "not allowed in this state". */
public abstract class TCPState {
    public String activeOpen(TCPConnection c) { return reject("activeOpen"); }

    public String passiveOpen(TCPConnection c) { return reject("passiveOpen"); }

    public String close(TCPConnection c) { return reject("close"); }

    public String acknowledge(TCPConnection c) { return reject("acknowledge"); }

    public String transmit(TCPConnection c, String data) { return reject("transmit"); }

    public abstract String name();

    protected void changeState(TCPConnection c, TCPState state) { c.changeState(state); }

    private String reject(String op) { return op + " ignored in " + name(); }
}
