package desktop;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

/**
 * Pantalla "Configurar controles" (F1 o F10). Se dibuja con Java2D en una imagen que el backend superpone a la ventana.
 * Teclado: flechas mover, ENTER cambiar, SUPR borrar, TAB cambiar de pestana, ESC cerrar. Joystick: cruceta + A, B cierra, LB/RB pestana.
 * Mouse: click en una celda para cambiarla.
 */
public final class ControlsMenu {
    public static final int W = 960, H = 540;
    private static final int TAB_KEYS = 0, TAB_PAD = 1, TAB_SET = 2;
    private static final int ROW_H = 31, TOP = 132;

    private static volatile boolean open;
    private static int tab = TAB_KEYS, row = 0, col = 0;
    private static boolean capturing;
    private static long captureUntil;
    private static boolean dirty = true;
    private static String msg = "";
    private static final BufferedImage img = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
    public static final int[] pixels = ((DataBufferInt) img.getRaster().getDataBuffer()).getData();
    private static volatile boolean fresh;

    private static final int NACT = Controls.Act.values().length;
    // pestanas Teclado/Joystick: acciones + restaurar + cerrar. Pestana Ajustes: 7 filas (ver S_*)
    private static final int S_DEAD = 0, S_STICK = 1, S_CUR = 2, S_SPD = 3, S_HIDE = 4, S_RESET = 5, S_CLOSE = 6;
    private static int nrows() { return tab == TAB_SET ? 7 : NACT + 2; }
    private static boolean isReset(int r) { return tab == TAB_SET ? r == S_RESET : r == NACT; }
    private static boolean isClose(int r) { return tab == TAB_SET ? r == S_CLOSE : r == NACT + 1; }

    private ControlsMenu() {}

    public static boolean isOpen() { return open; }
    public static boolean consumeFresh() { boolean f = fresh; fresh = false; return f; }

    public static void open() {
        open = true; capturing = false; row = 0; col = 0; msg = ""; dirty = true;
        Controls.padListener = ControlsMenu::padEdge;
    }

    public static void close() {
        if (!open) return;
        open = false; capturing = false;
        Controls.padListener = null;
        Controls.save();
    }

    /** Vuelve a dibujar si algo cambio. Devuelve true si hay una imagen nueva para subir a la GPU. */
    public static boolean render() {
        if (!open) return false;
        if (capturing && System.currentTimeMillis() > captureUntil) { capturing = false; msg = "Tiempo agotado"; dirty = true; }
        if (dirty) { draw(); dirty = false; fresh = true; }
        return consumeFresh();
    }

    // ------------------------------------------------------------------ entrada
    /** Tecla GLFW (press o repeat) mientras el menu esta abierto. */
    public static void key(int k, boolean repeat) {
        if (!open) return;
        dirty = true;
        if (capturing) {
            if (repeat) return;
            if (k == 256) { capturing = false; msg = "Cancelado"; return; }
            if (tab == TAB_KEYS) {
                if (Controls.reservedKey(k)) { msg = "Esa tecla esta reservada (ESC, F1, F9, F10, F11)"; return; }
                Controls.setKey(Controls.Act.values()[row], col, k);
                msg = Controls.Act.values()[row].label + " = " + Controls.keyName(k);
            } else msg = "Para el joystick apreta un boton del joystick";
            capturing = false;
            return;
        }
        switch (k) {
            case 256: close(); break;                                  // ESC
            case 265: row = (row + nrows() - 1) % nrows(); break;      // arriba
            case 264: row = (row + 1) % nrows(); break;                // abajo
            case 263: horiz(-1); break;
            case 262: horiz(1); break;
            case 258: switchTab(); break;                              // TAB
            case 257: case 335: activate(); break;                     // ENTER
            case 261: case 259: clearCell(); break;                    // SUPR / RETROCESO
            default: break;
        }
    }

    private static void switchTab() { switchTab(1); }
    private static void switchTab(int d) { tab = (tab + 3 + d) % 3; col = 0; row = Math.min(row, nrows() - 1); msg = ""; }

    /** Izquierda/derecha: elegir el casillero (1 o 2) o cambiar el valor de un ajuste. */
    private static void horiz(int d) {
        if (tab != TAB_SET) { col = d < 0 ? 0 : 1; return; }
        change(d);
    }

    private static void change(int d) {
        switch (row) {
            case S_DEAD: Controls.deadzone = Math.max(0.1f, Math.min(0.9f, Math.round((Controls.deadzone + d * 0.05f) * 100) / 100f)); break;
            case S_STICK: Controls.stickAsDpad = !Controls.stickAsDpad; break;
            case S_CUR: Controls.cursorEnabled = !Controls.cursorEnabled; break;
            case S_SPD: Controls.cursorSpeed = Math.max(1, Math.min(10, Controls.cursorSpeed + d)); break;
            case S_HIDE: Mods.hideControls = !Mods.hideControls; break;
            default: break;
        }
    }

    private static void clearCell() {
        if (tab == TAB_SET || row >= NACT) return;
        Controls.Act a = Controls.Act.values()[row];
        if (tab == TAB_KEYS) Controls.keys[a.ordinal()][col] = -1; else Controls.pad[a.ordinal()][col] = -1;
        msg = a.label + ": sin asignar";
    }

    private static void activate() {
        if (tab != TAB_SET && row < NACT) {
            capturing = true; captureUntil = System.currentTimeMillis() + 8000;
            msg = tab == TAB_KEYS ? "Presiona la tecla nueva (ESC cancela)" : "Presiona el boton del joystick";
        } else if (isReset(row)) {
            Controls.resetDefaults(); msg = "Controles restaurados";
        } else if (isClose(row)) close();
        else change(1);
    }

    /** Boton del joystick (borde). Devuelve true si el menu lo uso. */
    public static boolean padEdge(int b, boolean down) {
        if (!open) return false;
        if (!down) return true;
        dirty = true;
        if (capturing) {
            if (tab == TAB_PAD) {
                Controls.setPad(Controls.Act.values()[row], col, b);
                msg = Controls.Act.values()[row].label + " = " + Controls.padLabel(b);
            } else msg = "Para teclas usa el teclado";
            capturing = false;
            return true;
        }
        switch (b) {
            case 11: row = (row + nrows() - 1) % nrows(); break;
            case 13: row = (row + 1) % nrows(); break;
            case 14: horiz(-1); break;
            case 12: horiz(1); break;
            case 4: switchTab(-1); break;
            case 5: switchTab(1); break;
            case 0: activate(); break;
            case 1: close(); break;
            case 2: clearCell(); break;
            default: break;
        }
        return true;
    }

    /** Click del mouse, en coordenadas 0..1 dentro de la imagen del menu. */
    public static void click(double nx, double ny) {
        if (!open) return;
        double x = nx * W, y = ny * H;
        dirty = true;
        if (capturing) { capturing = false; msg = "Cancelado"; return; }
        if (y >= 70 && y < 110) {                       // pestanas
            if (x < 60 || x > W - 60) return;
            int t = (int) ((x - 60) / ((W - 120) / 3.0));
            if (t >= 0 && t < 3 && t != tab) { tab = t; col = 0; row = Math.min(row, nrows() - 1); msg = ""; }
            return;
        }
        int r = (int) ((y - TOP) / ROW_H);
        if (y < TOP || r < 0 || r >= nrows()) return;
        row = r;
        if (tab != TAB_SET && row < NACT) col = x >= 560 ? 1 : 0;
        if (tab == TAB_SET && row <= S_SPD) { change(x < 560 ? -1 : 1); return; }
        activate();
    }

    // ------------------------------------------------------------------ dibujo
    private static void draw() {
        Graphics2D g = img.createGraphics();
        try {
            g.setComposite(AlphaComposite.Src);
            g.setColor(new Color(0, 0, 0, 0));
            g.fillRect(0, 0, W, H);
            g.setComposite(AlphaComposite.SrcOver);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setColor(new Color(0, 0, 0, 175));
            g.fillRect(0, 0, W, H);
            g.setColor(new Color(28, 30, 38, 245));
            g.fill(new RoundRectangle2D.Float(40, 24, W - 80, H - 48, 22, 22));
            g.setColor(new Color(255, 210, 70));
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 26));
            g.drawString("CONFIGURAR CONTROLES", 64, 62);

            // pestanas
            String[] tabs = {"Teclado", "Joystick", "Ajustes"};
            for (int i = 0; i < 3; i++) {
                int x = 60 + i * ((W - 120) / 3), w = (W - 120) / 3 - 8;
                g.setColor(i == tab ? new Color(255, 210, 70) : new Color(60, 64, 78));
                g.fill(new RoundRectangle2D.Float(x, 74, w, 32, 12, 12));
                g.setColor(i == tab ? Color.BLACK : new Color(200, 205, 220));
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
                FontMetrics fm = g.getFontMetrics();
                g.drawString(tabs[i], x + (w - fm.stringWidth(tabs[i])) / 2, 96);
            }
            // encabezado
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
            g.setColor(new Color(150, 156, 175));
            if (tab == TAB_SET) g.drawString("Ajustes  (izquierda / derecha cambian el valor)", 70, TOP - 8);
            else {
                g.drawString("Accion", 70, TOP - 8);
                if (tab == TAB_KEYS) { g.drawString("Tecla 1", 330, TOP - 8); g.drawString("Tecla 2", 570, TOP - 8); }
                else { g.drawString("Boton 1", 330, TOP - 8); g.drawString("+ Boton 2", 570, TOP - 8); }
            }

            Controls.Act[] acts = Controls.Act.values();
            int nr = nrows();
            for (int r = 0; r < nr; r++) {
                int y = TOP + r * ROW_H;
                boolean sel = r == row;
                if (sel) { g.setColor(new Color(70, 76, 100)); g.fill(new RoundRectangle2D.Float(56, y, W - 112, ROW_H - 3, 10, 10)); }
                g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
                if (tab != TAB_SET && r < NACT) {
                    g.setColor(Color.WHITE);
                    g.drawString(acts[r].label, 70, y + 22);
                    for (int c = 0; c < 2; c++) {
                        String t = tab == TAB_KEYS ? name(Controls.keys[r][c]) : (Controls.pad[r][c] >= 0 ? Controls.padLabel(Controls.pad[r][c]) : "—");
                        cell(g, 320 + c * 240, y, 210, sel && col == c, capturing && sel && col == c, t);
                    }
                } else {
                    g.setColor(sel ? Color.WHITE : new Color(205, 210, 225));
                    String t;
                    if (tab == TAB_SET) {
                        switch (r) {
                            case S_DEAD: t = "Zona muerta de la palanca:  " + Math.round(Controls.deadzone * 100) + "%"; break;
                            case S_STICK: t = "Palanca izquierda como cruceta:  " + (Controls.stickAsDpad ? "SI" : "NO"); break;
                            case S_CUR: t = "Cursor con la palanca derecha (sin mouse):  " + (Controls.cursorEnabled ? "SI" : "NO"); break;
                            case S_SPD: t = "Velocidad del cursor:  " + Controls.cursorSpeed + " / 10"; break;
                            case S_HIDE: t = "Ocultar controles tactiles en pantalla:  " + (Mods.hideControls ? "SI" : "NO"); break;
                            case S_RESET: t = "Restaurar valores por defecto"; break;
                            default: t = "Guardar y cerrar";
                        }
                    } else t = isReset(r) ? "Restaurar valores por defecto" : "Guardar y cerrar";
                    g.drawString(t, 70, y + 22);
                }
            }
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
            g.setColor(new Color(255, 210, 70));
            g.drawString(msg, 64, H - 60);
            g.setColor(new Color(150, 156, 175));
            String help = tab == TAB_KEYS
                ? "Flechas: mover   ENTER: cambiar   SUPR: borrar   TAB: pestana   ESC: cerrar   (ESC siempre es Atras en el juego)"
                : tab == TAB_PAD
                ? "Cruceta: mover   A: cambiar   X: borrar   LB/RB: pestana   B: cerrar   (la palanca izquierda tambien mueve)"
                : "Izq/Der: cambiar valor   ENTER o A: alternar   LB/RB o TAB: pestana   B o ESC: cerrar";
            g.drawString(help, 64, H - 40);
        } finally { g.dispose(); }
    }

    private static String name(int k) { return k > 0 ? Controls.keyName(k) : "—"; }

    private static void cell(Graphics2D g, int x, int y, int w, boolean sel, boolean cap, String text) {
        g.setColor(cap ? new Color(190, 60, 60) : sel ? new Color(255, 210, 70) : new Color(45, 48, 60));
        g.fill(new RoundRectangle2D.Float(x, y + 3, w, ROW_H - 8, 8, 8));
        g.setColor(cap ? Color.WHITE : sel ? Color.BLACK : new Color(225, 228, 240));
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        String t = cap ? "..." : text;
        FontMetrics fm = g.getFontMetrics();
        g.drawString(t, x + (w - fm.stringWidth(t)) / 2, y + 22);
    }
}
