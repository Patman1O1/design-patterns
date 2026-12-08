package design_patterns.behavioral.command;

/** ConcreteCommand: pastes clipboard text at the end of a document. */
public class PasteCommand implements Command {
    private final Document document;
    private final String clipboard;
    private int position = -1;

    public PasteCommand(Document document, String clipboard) {
        this.document = document;
        this.clipboard = clipboard;
    }

    @Override
    public void execute() {
        position = document.length();
        document.insert(position, clipboard);
    }

    @Override
    public void unexecute() {
        if (position >= 0) {
            document.delete(position, clipboard.length());
        }
    }
}
