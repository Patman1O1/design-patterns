package design_patterns.structural.proxy;

/** RealSubject: an image that is expensive to load. */
public class Image implements Graphic {
    private static int loadCount;

    private final String fileName;
    private final int[] extent;

    public Image(String fileName) {
        this.fileName = fileName;
        this.extent = new int[] {640, 480};
        loadCount++; // stands in for expensive disk/network I/O
    }

    public static int getLoadCount() { return loadCount; }

    static void resetLoadCount() { loadCount = 0; }

    @Override
    public String draw() { return "Drawing " + fileName; }

    @Override
    public int[] getExtent() { return extent.clone(); }
}
