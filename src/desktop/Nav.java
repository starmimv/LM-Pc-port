package desktop;

import java.util.*;

/**
 * Navegacion de menus con cruceta/palanca/teclado. El juego original solo entiende toques, asi que se detecta
 * automaticamente donde estan los botones: cada widget del juego (menus.Button_*, CheckBox...) avisa cuando se dibuja
 * (enter/exit) y las llamadas a FrameBuffer.blit que hace en ese rato (rect) dan su rectangulo en pantalla virtual.
 * Corre todo en el hilo de render, sin sincronizacion.
 */
public final class Nav {
    public static final class Entry {
        public Object w; public float x0, y0, x1, y1;
        public float cx() { return (x0 + x1) / 2; }
        public float cy() { return (y0 + y1) / 2; }
    }

    private static final List<Entry> cur = new ArrayList<>();
    private static volatile List<Entry> last = new ArrayList<>();
    private static final ArrayList<List<float[]>> stack = new ArrayList<>();
    private static final ArrayList<Object> wstack = new ArrayList<>();

    /** Lo setea el backend cada cuadro: true cuando se ven los menus fuera del juego. */
    public static boolean menuMode;
    /** Modo manual (en pleno juego, con el boton MENU del joystick). */
    public static boolean manual;
    /** Mostrar el recuadro: se prende al usar cruceta/teclas y se apaga al mover el mouse. */
    public static boolean show;
    public static boolean enabled = true;

    private static float fx = -1, fy = -1;     // centro del ultimo foco
    private static Entry focus;
    private static int heldDir = -1; private static long nextRepeat;

    private Nav() {}

    public static boolean active() { return enabled && (menuMode || manual); }
    public static Entry focus() { return focus; }
    public static List<Entry> entries() { return last; }

    // ---- llamados desde el codigo parcheado del juego (hilo de render)
    public static int nEnter, nRect, nExit;
    public static void enter(Object w) { nEnter++; stack.add(new ArrayList<>()); wstack.add(w); }
    public static void rect(float x, float y, float w, float h) { nRect++;
        int n = stack.size();
        if (n == 0 || !(w > 0) || !(h > 0)) return;
        stack.get(n - 1).add(new float[]{x, y, x + w, y + h});
    }
    public static void exit() {
        int n = stack.size();
        if (n == 0) return;
        List<float[]> rs = stack.remove(n - 1);
        Object w = wstack.remove(n - 1);
        // unir rectangulos que se tocan: queda uno por "boton"
        boolean merged = true;
        while (merged) {
            merged = false;
            outer:
            for (int i = 0; i < rs.size(); i++) for (int j = i + 1; j < rs.size(); j++) {
                float[] a = rs.get(i), b = rs.get(j);
                if (a[0] <= b[2] + 3 && b[0] <= a[2] + 3 && a[1] <= b[3] + 3 && b[1] <= a[3] + 3) {
                    a[0] = Math.min(a[0], b[0]); a[1] = Math.min(a[1], b[1]); a[2] = Math.max(a[2], b[2]); a[3] = Math.max(a[3], b[3]);
                    rs.remove(j); merged = true; break outer;
                }
            }
        }
        float W = Math.max(1, Env.width), H = Math.max(1, Env.height);
        for (float[] r : rs) {
            float rw = r[2] - r[0], rh = r[3] - r[1];
            if (rw < 14 || rh < 14 || rw > W * 0.85f || rh > H * 0.85f) continue;
            addEntry(w, r[0], r[1], r[2], r[3]);
        }
    }

    private static void addEntry(Object w, float x0, float y0, float x1, float y1) {
        for (Entry e : cur) {   // el mismo boton dibujado dos veces en el mismo lugar
            if (Math.abs(e.cx() - (x0 + x1) / 2) < 6 && Math.abs(e.cy() - (y0 + y1) / 2) < 6) {
                if ((x1 - x0) * (y1 - y0) > (e.x1 - e.x0) * (e.y1 - e.y0)) { e.x0 = x0; e.y0 = y0; e.x1 = x1; e.y1 = y1; }
                return;
            }
        }
        Entry e = new Entry(); e.w = w; e.x0 = x0; e.y0 = y0; e.x1 = x1; e.y1 = y1; cur.add(e);
    }

    /** Botones propios del programa (por ejemplo el de "Controles") para que tambien se puedan elegir. */
    public static void addExtra(Object tag, float x0, float y0, float x1, float y1) { addEntry(tag, x0, y0, x1, y1); }

    // ---- por cuadro
    public static void beginFrame() { cur.clear(); stack.clear(); wstack.clear(); }

    public static void endFrame() {
        last = new ArrayList<>(cur);
        if (!active()) { focus = null; return; }
        if (last.isEmpty()) { focus = null; return; }
        // mantener el foco en lo mas parecido al anterior
        Entry best = null; float bd = Float.MAX_VALUE;
        if (fx >= 0) for (Entry e : last) {
            float d = dist(e.cx(), e.cy(), fx, fy);
            if (d < bd) { bd = d; best = e; }
        }
        if (best == null || bd > Math.max(Env.width, Env.height) * 0.5f) {
            // sin foco previo: el boton mas "principal" = el mas cercano al centro de la pantalla
            best = null; bd = Float.MAX_VALUE;
            for (Entry e : last) {
                float d = dist(e.cx(), e.cy(), Env.width / 2f, Env.height / 2f);
                if (d < bd) { bd = d; best = e; }
            }
        }
        focus = best;
        if (best != null) { fx = best.cx(); fy = best.cy(); }
    }

    private static float dist(float x, float y, float a, float b) { return (float) Math.hypot(x - a, y - b); }

    // ---- entrada. dir: 0 izquierda, 1 derecha, 2 arriba, 3 abajo
    public static void move(int dir) {
        show = true;
        List<Entry> l = last;
        if (l.isEmpty()) return;
        if (focus == null) { endFrame(); if (focus == null) return; }
        Entry f = focus, best = null; float bs = Float.MAX_VALUE;
        for (Entry e : l) {
            if (e == f) continue;
            float dx = e.cx() - f.cx(), dy = e.cy() - f.cy(), p, q;
            switch (dir) {
                case 0: p = -dx; q = Math.abs(dy); break;
                case 1: p = dx; q = Math.abs(dy); break;
                case 2: p = -dy; q = Math.abs(dx); break;
                default: p = dy; q = Math.abs(dx); break;
            }
            if (p < 4) continue;
            if (q > p * 2.5f + 40) continue;               // demasiado de costado para esa direccion
            float s = p + q * 2f;
            if (s < bs) { bs = s; best = e; }
        }
        if (best != null) { focus = best; fx = best.cx(); fy = best.cy(); }
    }

    /** Boton apretado/soltado: devuelve true si se uso. */
    public static void dirEvent(int dir, boolean down) {
        if (down) { move(dir); heldDir = dir; nextRepeat = System.currentTimeMillis() + 380; }
        else if (heldDir == dir) heldDir = -1;
    }

    public static void tick() {
        if (heldDir >= 0 && active()) {
            long n = System.currentTimeMillis();
            if (n >= nextRepeat) { move(heldDir); nextRepeat = n + 130; }
        } else heldDir = -1;
    }

    public static void toggleManual() { manual = !manual; show = manual; if (manual) { fx = -1; } }
    public static void clearManual() { manual = false; }

    /** Rectangulo que hay que tocar para "apretar" el foco; null si no hay. */
    public static Entry clickTarget() { return focus; }

    public static void forgetFocus() { fx = -1; focus = null; }
}
