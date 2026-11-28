package android.graphics;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class Bitmap {
    public BufferedImage img;
    public Bitmap() {}
    public Bitmap(BufferedImage i) { img = i; }
    public static class Config {
        public static Config ARGB_8888 = new Config(), RGB_565 = new Config(), ALPHA_8 = new Config();
        public Config() {}
    }
    public static Bitmap createBitmap(int w, int h, Config c) { return new Bitmap(new BufferedImage(Math.max(1, w), Math.max(1, h), BufferedImage.TYPE_INT_ARGB)); }
    public static Bitmap createBitmap(Bitmap src, int x, int y, int w, int h, Matrix m, boolean filter) {
        BufferedImage sub = src.img.getSubimage(x, y, w, h);
        if (m == null) {
            BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            java.awt.Graphics2D g0 = out.createGraphics(); g0.drawImage(sub, 0, 0, null); g0.dispose();
            return new Bitmap(out);
        }
        AffineTransform t = m.toAffine();
        java.awt.geom.Rectangle2D rb = t.createTransformedShape(new java.awt.geom.Rectangle2D.Float(0, 0, w, h)).getBounds2D();
        int nw = Math.max(1, (int) Math.round(rb.getWidth())), nh = Math.max(1, (int) Math.round(rb.getHeight()));
        BufferedImage out = new BufferedImage(nw, nh, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = out.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, filter ? java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR : java.awt.RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        AffineTransform full = new AffineTransform(); full.translate(-rb.getX(), -rb.getY()); full.concatenate(t);
        g.drawImage(sub, full, null); g.dispose();
        return new Bitmap(out);
    }
    /** Lee pixeles R,G,B,A (orden de memoria de ARGB_8888 en Android). */
    public void copyPixelsFromBuffer(Buffer b) {
        int w = img.getWidth(), h = img.getHeight();
        if (b instanceof ByteBuffer) {
            ByteBuffer bb = (ByteBuffer) b;
            for (int i = 0; i < w * h && bb.remaining() >= 4; i++) {
                int r = bb.get() & 0xFF, g = bb.get() & 0xFF, bl = bb.get() & 0xFF, a = bb.get() & 0xFF;
                img.setRGB(i % w, i / w, (a << 24) | (r << 16) | (g << 8) | bl);
            }
        } else if (b instanceof java.nio.IntBuffer) {
            java.nio.IntBuffer ib = (java.nio.IntBuffer) b;
            for (int i = 0; i < w * h && ib.remaining() > 0; i++) { int p = ib.get(); img.setRGB(i % w, i / w, ((p & 0xFF) << 16) | (p & 0xFF00FF00) | ((p >> 16) & 0xFF)); }
        }
    }
    /** Copia los píxeles como bytes R,G,B,A (orden de memoria de ARGB_8888 en Android). */
    public void copyPixelsToBuffer(Buffer b) {
        int w = img.getWidth(), h = img.getHeight();
        int[] px = img.getRGB(0, 0, w, h, null, 0, w);
        if (b instanceof ByteBuffer) {
            ByteBuffer bb = (ByteBuffer) b;
            for (int p : px) { bb.put((byte) (p >> 16)); bb.put((byte) (p >> 8)); bb.put((byte) p); bb.put((byte) (p >>> 24)); }
        } else if (b instanceof java.nio.IntBuffer) {
            java.nio.IntBuffer ib = (java.nio.IntBuffer) b;
            for (int p : px) ib.put(((p & 0xFF) << 16) | (p & 0xFF00FF00) | ((p >> 16) & 0xFF));
        }
    }
    public void eraseColor(int c) { java.awt.Graphics2D g = img.createGraphics(); g.setComposite(java.awt.AlphaComposite.Src); g.setColor(new java.awt.Color(c, true)); g.fillRect(0, 0, img.getWidth(), img.getHeight()); g.dispose(); }
    public int getHeight() { return img.getHeight(); }
    public int getWidth() { return img.getWidth(); }
    public int getPixel(int x, int y) { return img.getRGB(x, y); }
    public void getPixels(int[] px, int off, int stride, int x, int y, int w, int h) { img.getRGB(x, y, w, h, px, off, stride); }
    public int getRowBytes() { return img.getWidth() * 4; }
    public void recycle() {}
    public void setPixel(int x, int y, int c) { img.setRGB(x, y, c); }
}
