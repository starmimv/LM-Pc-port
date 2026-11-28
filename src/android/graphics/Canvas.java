package android.graphics;

import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class Canvas {
    private Bitmap bmp;
    public Canvas() {}
    public Canvas(Bitmap b) { bmp = b; }
    private Graphics2D g(Paint p) {
        Graphics2D g = bmp.img.createGraphics();
        Object h = (p == null || p.filter) ? RenderingHints.VALUE_INTERPOLATION_BILINEAR : RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, h);
        return g;
    }
    public void drawBitmap(Bitmap b, float x, float y, Paint p) { if (bmp == null) return; Graphics2D g = g(p); g.drawImage(b.img, Math.round(x), Math.round(y), null); g.dispose(); }
    public void drawBitmap(Bitmap b, Rect s, Rect d, Paint p) {
        if (bmp == null) return; Graphics2D g = g(p);
        int sw = b.getWidth(), sh = b.getHeight();
        if (s == null) s = new Rect(0, 0, sw, sh);
        g.drawImage(b.img, d.left, d.top, d.right, d.bottom, s.left, s.top, s.right, s.bottom, null); g.dispose();
    }
    public void drawText(String t, float x, float y, Paint p) {
        if (bmp == null || t == null || p == null) return;
        Graphics2D g = bmp.img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, p.antiAlias ? RenderingHints.VALUE_TEXT_ANTIALIAS_ON : RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g.setFont(p.awtFont());
        g.setColor(new java.awt.Color(p.color, true));
        g.drawString(t, x, y);
        g.dispose();
    }
    public void drawColor(int c) { if (bmp != null) bmp.eraseColor(c); }
    public int getHeight() { return bmp == null ? 0 : bmp.getHeight(); }
    public int getWidth() { return bmp == null ? 0 : bmp.getWidth(); }
}
