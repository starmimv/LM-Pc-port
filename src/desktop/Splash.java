package desktop;

import java.awt.*;
import javax.swing.*;

/** Pantalla de carga de LM.exe: Decompilando APK -> Comenzando compilacion -> Iniciando el juego. */
public final class Splash {
    private static JWindow win;
    private static volatile int step = 0;
    private static JPanel panel;
    private static final String[] NAMES = {"Decompilando APK", "Comenzando compilacion", "Iniciando el juego"};

    private Splash() {}

    private static boolean ok() {
        try { return !GraphicsEnvironment.isHeadless() && !GraphicsEnvironment.getLocalGraphicsEnvironment().isHeadlessInstance(); }
        catch (Throwable t) { return false; }
    }

    /** n = 1..3: etapa actual (las anteriores se ven como listas). */
    public static void step(int n) {
        step = n;
        System.out.println("[carga] " + NAMES[Math.max(0, Math.min(2, n - 1))]);
        if (!ok()) return;
        try {
            SwingUtilities.invokeLater(() -> {
                try {
                    if (win == null) build();
                    panel.repaint();
                } catch (Throwable t) { win = null; }
            });
        } catch (Throwable t) { }
    }

    private static void build() {
        win = new JWindow();
        win.setAlwaysOnTop(true);
        panel = new JPanel() {
            private final long t0 = System.currentTimeMillis();
            { new Timer(60, e -> repaint()).start(); }
            @Override protected void paintComponent(Graphics g0) {
                Graphics2D g = (Graphics2D) g0;
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                int w = getWidth(), h = getHeight();
                g.setColor(new Color(24, 26, 34)); g.fillRect(0, 0, w, h);
                g.setColor(new Color(255, 210, 70)); g.setStroke(new BasicStroke(3f)); g.drawRect(1, 1, w - 3, h - 3);
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28)); g.drawString("LOST MINER  -  PC PORT", 28, 52);
                g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
                for (int i = 0; i < 3; i++) {
                    int y = 98 + i * 32; int n = i + 1;
                    String mark = n < step ? "✔" : n == step ? "▶" : "•";
                    g.setColor(n < step ? new Color(120, 220, 120) : n == step ? Color.WHITE : new Color(110, 115, 135));
                    g.drawString(mark + "  " + NAMES[i] + (n == step ? "..." : ""), 40, y);
                }
                // barra animada
                int bx = 28, by = h - 38, bw = w - 56, bh = 12;
                g.setColor(new Color(50, 54, 70)); g.fillRoundRect(bx, by, bw, bh, 12, 12);
                double ph = ((System.currentTimeMillis() - t0) % 1400) / 1400.0;
                int sw = bw / 4, sx = bx + (int) ((bw - sw) * (0.5 - 0.5 * Math.cos(ph * 2 * Math.PI)));
                g.setColor(new Color(255, 210, 70)); g.fillRoundRect(sx, by, sw, bh, 12, 12);
            }
        };
        panel.setPreferredSize(new Dimension(520, 230));
        win.setContentPane(panel);
        win.pack();
        win.setLocationRelativeTo(null);
        win.setVisible(true);
    }

    public static void close() {
        if (!ok()) return;
        try { SwingUtilities.invokeLater(() -> { if (win != null) { win.dispose(); win = null; } }); } catch (Throwable t) { }
    }
}
