package design_patterns.behavioral.command;

/** Receiver: knows how to perform the operations. */
public class Document {
    private final StringBuilder text = new StringBuilder();

    public void insert(int position, String s) { text.insert(position, s); }

    public void delete(int position, int length) { text.delete(position, position + length); }

    public int length() { return text.length(); }

    public String getText() { return text.toString(); }
}
