package android.graphics;

import java.awt.Font;

public class Typeface {
    public static final int NORMAL = 0, BOLD = 1, ITALIC = 2, BOLD_ITALIC = 3;
    public final Font font;
    private final int style;
    public Typeface(Font f, int style) { font = f; this.style = style; }
    public Typeface() { this(new Font(Font.SANS_SERIF, Font.PLAIN, 12), 0); }
    public static Typeface DEFAULT = new Typeface(new Font(Font.SANS_SERIF, Font.PLAIN, 12), 0);
    public static Typeface DEFAULT_BOLD = new Typeface(new Font(Font.SANS_SERIF, Font.BOLD, 12), BOLD);
    public static Typeface MONOSPACE = new Typeface(new Font(Font.MONOSPACED, Font.PLAIN, 12), 0);
    public static Typeface SANS_SERIF = DEFAULT;
    public static Typeface SERIF = new Typeface(new Font(Font.SERIF, Font.PLAIN, 12), 0);
    private static int awt(int s) { return (s & BOLD) != 0 ? (((s & ITALIC) != 0) ? Font.BOLD | Font.ITALIC : Font.BOLD) : (((s & ITALIC) != 0) ? Font.ITALIC : Font.PLAIN); }
    public static Typeface create(Typeface f, int style) { return new Typeface((f == null ? DEFAULT.font : f.font).deriveFont(awt(style)), style); }
    public static Typeface create(Typeface f, int w, boolean italic) { return create(f, italic ? ITALIC : NORMAL); }
    public static Typeface create(String name, int style) { return new Typeface(new Font(name == null ? Font.SANS_SERIF : name, awt(style), 12), style); }
    public static Typeface defaultFromStyle(int style) { return create(DEFAULT, style); }
    public static Typeface createFromAsset(android.content.res.AssetManager am, String path) {
        try (java.io.InputStream in = am.open(path)) {
            return new Typeface(Font.createFont(Font.TRUETYPE_FONT, in), 0);
        } catch (Throwable t) { System.err.println("[Typeface] no se pudo cargar " + path + ": " + t); return DEFAULT; }
    }
    public static Typeface createFromFile(java.io.File f) {
        try { return new Typeface(Font.createFont(Font.TRUETYPE_FONT, f), 0); } catch (Throwable t) { return DEFAULT; }
    }
    public static Typeface createFromFile(String p) { return createFromFile(new java.io.File(p)); }
    public int getStyle() { return style; }
    public boolean isBold() { return (style & BOLD) != 0; }
    public boolean isItalic() { return (style & ITALIC) != 0; }
}
