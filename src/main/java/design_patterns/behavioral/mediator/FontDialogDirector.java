package design_patterns.behavioral.mediator;

import java.util.List;

/** ConcreteMediator: coordinates the widgets of a font dialog box. */
public class FontDialogDirector extends DialogDirector {
    private ListBox fontList;
    private EntryField fontName;
    private Button ok;
    private Button cancel;
    private String result = "";

    @Override
    protected void createWidgets() {
        fontList = new ListBox(this);
        fontList.setList(List.of("Helvetica", "Times", "Courier"));
        fontName = new EntryField(this);
        ok = new Button(this);
        cancel = new Button(this);
        cancel.setEnabled(true);
    }

    @Override
    public void widgetChanged(Widget widget) {
        if (widget == fontList) {
            fontName.setText(fontList.getSelection());
            ok.setEnabled(true);
        } else if (widget == fontName) {
            ok.setEnabled(!fontName.getText().isBlank());
        } else if (widget == ok) {
            result = "Applied font " + fontName.getText();
        } else if (widget == cancel) {
            result = "Cancelled";
        }
    }

    public ListBox getFontList() { return fontList; }

    public EntryField getFontName() { return fontName; }

    public Button getOk() { return ok; }

    public Button getCancel() { return cancel; }

    public String getResult() { return result; }
}
