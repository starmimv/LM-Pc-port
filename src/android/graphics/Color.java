package android.graphics;
public class Color {
    public static final int BLACK = 0xFF000000, WHITE = 0xFFFFFFFF, TRANSPARENT = 0;
    public Color() {}
    public static int argb(int a, int r, int g, int b) { return (a << 24) | (r << 16) | (g << 8) | b; }
    public static int red(int c) { return (c >> 16) & 255; }
    public static int green(int c) { return (c >> 8) & 255; }
    public static int blue(int c) { return c & 255; }
    public static int alpha(int c) { return c >>> 24; }
    public static int parseColor(String s) {
        if (s.startsWith("#")) { long v = Long.parseLong(s.substring(1), 16); return (int) (s.length() == 7 ? (0xFF000000L | v) : v); }
        throw new IllegalArgumentException(s);
    }
}
