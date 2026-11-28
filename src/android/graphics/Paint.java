package android.graphics;

import java.awt.Font;
import java.awt.image.BufferedImage;

public class Paint {
    public boolean filter = true;
    public boolean antiAlias = true;
    public int color = 0xFF000000;
    public float textSize = 12f;
    public Typeface typeface = Typeface.DEFAULT;
    public Paint() {}
    public Paint(int flags) {}
    public Paint(Paint o) { if (o != null) { filter = o.filter; antiAlias = o.antiAlias; color = o.color; textSize = o.textSize; typeface = o.typeface; } }
    public void setAntiAlias(boolean b) { antiAlias = b; }
    public void setDither(boolean b) {}
    public void setFilterBitmap(boolean b) { filter = b; }
    public void setColor(int c) { color = c; }
    public int getColor() { return color; }
    public void setAlpha(int a) { color = (color & 0x00FFFFFF) | ((a & 0xFF) << 24); }
    public int getAlpha() { return color >>> 24; }
    public void setTextSize(float s) { textSize = s; }
    public float getTextSize() { return textSize; }
    public Typeface setTypeface(Typeface t) { typeface = t == null ? Typeface.DEFAULT : t; return t; }
    public Typeface getTypeface() { return typeface; }

    public Font awtFont() { return typeface.font.deriveFont(Math.max(1f, textSize)); }
    private static final java.awt.Graphics2D TMP = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private java.awt.FontMetrics fm() {
        synchronized (TMP) {
            TMP.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, antiAlias ? java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON : java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
            TMP.setRenderingHint(java.awt.RenderingHints.KEY_FRACTIONALMETRICS, java.awt.RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            return TMP.getFontMetrics(awtFont());
        }
    }
    public float measureText(String s) { if (s == null || s.isEmpty()) return 0f; synchronized (TMP) { return (float) fm().getStringBounds(s, TMP).getWidth(); } }
    public float measureText(String s, int a, int b) { return measureText(s.substring(a, b)); }
    public int getFontMetricsInt(FontMetricsInt m) {
        java.awt.FontMetrics f = fm();
        if (m != null) { m.ascent = -f.getAscent(); m.descent = f.getDescent(); m.top = -f.getMaxAscent(); m.bottom = f.getMaxDescent(); m.leading = f.getLeading(); }
        return f.getHeight();
    }
    public FontMetricsInt getFontMetricsInt() { FontMetricsInt m = new FontMetricsInt(); getFontMetricsInt(m); return m; }
    public float getFontMetrics(FontMetrics m) { FontMetricsInt i = getFontMetricsInt(); m.ascent = i.ascent; m.descent = i.descent; m.top = i.top; m.bottom = i.bottom; m.leading = i.leading; return i.descent - i.ascent + i.leading; }
    public FontMetrics getFontMetrics() { FontMetrics m = new FontMetrics(); getFontMetrics(m); return m; }
    public static class FontMetricsInt { public int ascent, bottom, descent, leading, top; public FontMetricsInt() {} }
    public static class FontMetrics { public float ascent, bottom, descent, leading, top; public FontMetrics() {} }
}
