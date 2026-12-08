package design_patterns.behavioral.mediator;

import java.util.List;

/** ConcreteColleague. */
public class ListBox extends Widget {
    private List<String> items = List.of();
    private String selection;

    public ListBox(DialogDirector director) { super(director); }

    public void setList(List<String> items) { this.items = List.copyOf(items); }

    public List<String> getItems() { return items; }

    public String getSelection() { return selection; }

    /** Simulates the user selecting an item. */
    public void select(String item) {
        if (!items.contains(item)) {
            throw new IllegalArgumentException("No such item: " + item);
        }
        selection = item;
        changed();
    }
}
