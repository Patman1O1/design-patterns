package design_patterns.behavioral.template_method;

/** ConcreteClass that also overrides a hook. */
public class ImageView extends View {
    private final String file;

    public ImageView(String file) { this.file = file; }

    @Override
    protected void setFocus() {
        super.setFocus();
        log("clip to image bounds");
    }

    @Override
    protected void doDisplay() { log("draw image: " + file); }
}
