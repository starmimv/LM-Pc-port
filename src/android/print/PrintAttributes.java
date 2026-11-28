package android.print;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class PrintAttributes {
    public PrintAttributes() {}
    public boolean equals(java.lang.Object p0) { return false; }
    public int getColorMode() { return 0; }
    public int getDuplexMode() { return 0; }
    public android.print.PrintAttributes.MediaSize getMediaSize() { return null; }
    public android.print.PrintAttributes.Margins getMinMargins() { return null; }
    public android.print.PrintAttributes.Resolution getResolution() { return null; }
    public static class Builder {
        public Builder() {}
        public android.print.PrintAttributes build() { return desktop.Env.newStub(android.print.PrintAttributes.class); }
        public android.print.PrintAttributes.Builder setColorMode(int p0) { return this; }
        public android.print.PrintAttributes.Builder setDuplexMode(int p0) { return this; }
        public android.print.PrintAttributes.Builder setMediaSize(android.print.PrintAttributes.MediaSize p0) { return this; }
        public android.print.PrintAttributes.Builder setMinMargins(android.print.PrintAttributes.Margins p0) { return this; }
        public android.print.PrintAttributes.Builder setResolution(android.print.PrintAttributes.Resolution p0) { return this; }
    }
    public static class Margins {
        public Margins() {}
        public Margins(int p0, int p1, int p2, int p3) {}
    }
    public static class MediaSize {
        public MediaSize() {}
        public static android.print.PrintAttributes.MediaSize UNKNOWN_LANDSCAPE;
        public static android.print.PrintAttributes.MediaSize UNKNOWN_PORTRAIT;
        public boolean isPortrait() { return false; }
    }
    public static class Resolution {
        public Resolution() {}
    }
}
