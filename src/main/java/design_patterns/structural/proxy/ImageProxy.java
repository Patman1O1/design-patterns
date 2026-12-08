package design_patterns.structural.proxy;

/**
 * Virtual proxy: stands in for an Image and creates it only when it is
 * actually needed for drawing.
 */
public class ImageProxy implements Graphic {
    private final String fileName;
    private int[] extent; // cached so layout can happen without loading
    private Image image;

    public ImageProxy(String fileName) { this.fileName = fileName; }

    public boolean isLoaded() { return image != null; }

    @Override
    public String draw() { return getImage().draw(); }

    @Override
    public int[] getExtent() {
        if (extent == null) {
            extent = getImage().getExtent();
        }
        return extent.clone();
    }

    /** Lets the document store the extent so it can be laid out without loading. */
    public void setExtent(int width, int height) { this.extent = new int[] {width, height}; }

    private Image getImage() {
        if (image == null) {
            image = new Image(fileName);
        }
        return image;
    }
}
