package design_patterns.behavioral.mediator;

/** ConcreteColleague. */
public class EntryField extends Widget {
    private String text = "";

    public EntryField(DialogDirector director) { super(director); }

    public String getText() { return text; }

    /** Set programmatically (does not notify the director). */
    public void setText(String text) { this.text = text; }

    /** Simulates the user typing. */
    public void type(String text) {
        this.text = text;
        changed();
    }
}
