package desktop;

import java.io.File;

/** Punteros del joystick: cruz (glifos/puntero.png), flecha, o cualquier .png de la carpeta punteros. */
public final class Pointer {
    public int[] px; public int w, h; public boolean arrow, custom;

    private static final String[] ARROW = {
        "X..........", "XX.........", "XWX........", "XWWX.......", "XWWWX......", "XWWWWX.....", "XWWWWWX....", "XWWWWWWX...",
        "XWWWWWWWX..", "XWWWWWXXXX.", "XWWXWWX....", "XWX.XWWX...", "XX..XWWX...", "X....XWWX..", ".....XWWX..", "......XX..." };

    public static java.util.List<String> styles() {
        java.util.List<String> l = new java.util.ArrayList<>(java.util.Arrays.asList("cruz", "flecha"));
        File[] pf = Main.core("punteros").listFiles((d, n) -> n.toLowerCase().endsWith(".png"));
        if (pf != null) { java.util.Arrays.sort(pf); for (File f : pf) l.add(f.getName().replaceFirst("(?i)\\.png$", "")); }
        return l;
    }

    public static Pointer build(String est) {
        Pointer p = new Pointer();
        if (est == null) est = "cruz";
        p.arrow = est.equalsIgnoreCase("flecha");
        if (!p.arrow && !est.equalsIgnoreCase("cruz")) {
            try {
                java.awt.image.BufferedImage bi = javax.imageio.ImageIO.read(new File(Main.core("punteros"), est.toLowerCase().endsWith(".png") ? est : est + ".png"));
                p.w = bi.getWidth(); p.h = bi.getHeight(); p.px = bi.getRGB(0, 0, p.w, p.h, null, 0, p.w); p.custom = true; return p;
            } catch (Throwable t) { System.out.println("[puntero] no pude cargar '" + est + "': " + t + " (uso la cruz)"); }
        }
        if (p.arrow) {
            p.w = ARROW[0].length(); p.h = ARROW.length; p.px = new int[p.w * p.h];
            for (int y = 0; y < p.h; y++) for (int x = 0; x < p.w; x++) { char c = ARROW[y].charAt(x); p.px[y * p.w + x] = c == 'X' ? 0xFF000000 : c == 'W' ? 0xFFFFFFFF : 0; }
            return p;
        }
        int[] src = null; int w = 5, h = 5;
        try {
            File f = new File(Main.core("glifos"), "puntero.png");
            if (f.isFile()) { java.awt.image.BufferedImage bi = javax.imageio.ImageIO.read(f); w = bi.getWidth(); h = bi.getHeight(); src = bi.getRGB(0, 0, w, h, null, 0, w); }
        } catch (Throwable t) { src = null; }
        if (src == null) { w = h = 5; src = new int[25]; for (int i = 0; i < 5; i++) { src[2 * 5 + i] = 0xFFFFFFFF; src[i * 5 + 2] = 0xFFFFFFFF; } }
        p.w = w + 2; p.h = h + 2; p.px = new int[p.w * p.h];
        for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) {
            if ((src[y * w + x] >>> 24) < 40) continue;
            for (int dy = -1; dy <= 1; dy++) for (int dx = -1; dx <= 1; dx++) { int o = (y + 1 + dy) * p.w + x + 1 + dx; if (p.px[o] == 0) p.px[o] = 0xFF000000; }
        }
        for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) if ((src[y * w + x] >>> 24) >= 40) p.px[(y + 1) * p.w + x + 1] = 0xFFFFFFFF;
        return p;
    }
}
