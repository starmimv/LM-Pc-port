package android.graphics;

import java.io.InputStream;

public class BitmapFactory {
    public BitmapFactory() {}
    public static class Options {
        public Bitmap.Config inPreferredConfig;
        public boolean inScaled, inJustDecodeBounds;
        public Options() {}
    }
    public static Bitmap decodeStream(InputStream in) { return decodeStream(in, null, null); }
    public static Bitmap decodeStream(InputStream in, Rect pad, Options o) {
        try {
            java.awt.image.BufferedImage i = javax.imageio.ImageIO.read(in);
            if (i == null) return null;
            java.awt.image.BufferedImage out = new java.awt.image.BufferedImage(i.getWidth(), i.getHeight(), java.awt.image.BufferedImage.TYPE_INT_ARGB);
            java.awt.Graphics2D g = out.createGraphics(); g.drawImage(i, 0, 0, null); g.dispose();
            return new Bitmap(out);
        } catch (Exception e) { e.printStackTrace(); return null; }
    }
}
