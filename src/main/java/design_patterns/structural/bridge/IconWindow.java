package design_patterns.structural.bridge;

/** RefinedAbstraction: a window that shows an icon. */
public class IconWindow extends Window {
    private final String bitmapName;

    public IconWindow(WindowImp imp, String bitmapName) {
        super(imp);
        this.bitmapName = bitmapName;
    }

    @Override
    public String drawContents() {
        return drawRect(0, 0, 32, 32) + "; " + drawText(bitmapName, 0, 40);
    }
}
