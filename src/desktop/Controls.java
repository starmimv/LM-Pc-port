package desktop;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Configuracion de controles de teclado y joystick (sin dependencias de LWJGL: usa los codigos de GLFW como numeros).
 * Cada ACCION del juego se traduce al KEYCODE de Android que el juego espera. Se guarda en config/controles.txt.
 */
public final class Controls {
    public static final int ACTION_DOWN = 0, ACTION_UP = 1;

    public interface Sink { void key(int action, int androidCode, int source); }
    /** El menu de configuracion se engancha aca para recibir los botones del joystick. */
    /** Navegacion de menus: si devuelve true se uso el evento y no llega al juego. */
    public interface NavHook { boolean act(Act a, boolean down, Sink s); }
    public static volatile NavHook nav;
    public interface PadListener { boolean padEdge(int button, boolean down); }

    public enum Act {
        IZQUIERDA(21, "Izquierda"), DERECHA(22, "Derecha"), ARRIBA(19, "Arriba"), ABAJO(20, "Abajo"),
        A(96, "Boton A"), B(97, "Boton B"), ATRAS(4, "Atras / Pausa"),
        CLICK(-1, "Click del cursor"),
        MENU(-2, "Menu (elegir botones)");
        public final int code; public final String label;
        Act(int c, String l) { code = c; label = l; }
    }
    static final int NA = Act.values().length;

    // ---- botones del joystick (numeracion GLFW gamepad) + 2 gatillos virtuales
    public static final int PAD_BUTTONS = 17;
    static final String[] PAD_NAMES = {"A", "B", "X", "Y", "LB", "RB", "SELECT", "START", "GUIA", "L3", "R3",
        "CRUZ_ARRIBA", "CRUZ_DERECHA", "CRUZ_ABAJO", "CRUZ_IZQUIERDA", "LT", "RT"};
    /** Nombre para mostrar: START y SELECT se ven como en Switch/Xbox. */
    public static String padLabel(int b) { return b == 7 ? "START (+)" : b == 6 ? "SELECT (-)" : padName(b); }

    // ---- teclado
    private static final Map<String, Integer> KEY_BY_NAME = new LinkedHashMap<>();
    private static final Map<Integer, String> NAME_BY_KEY = new HashMap<>();
    private static void key(String n, int k) { KEY_BY_NAME.put(n, k); NAME_BY_KEY.put(k, n); }
    static {
        for (char c = 'A'; c <= 'Z'; c++) key("" + c, c);
        for (char c = '0'; c <= '9'; c++) key("" + c, c);
        key("ESPACIO", 32); key("COMA", 44); key("MENOS", 45); key("PUNTO", 46); key("BARRA", 47);
        key("PUNTOYCOMA", 59); key("IGUAL", 61); key("CORCHETE_IZQ", 91); key("BARRA_INVERSA", 92); key("CORCHETE_DER", 93);
        key("ESC", 256); key("ENTER", 257); key("TAB", 258); key("RETROCESO", 259); key("INSERT", 260); key("SUPR", 261);
        key("DERECHA", 262); key("IZQUIERDA", 263); key("ABAJO", 264); key("ARRIBA", 265);
        key("REPAG", 266); key("AVPAG", 267); key("INICIO", 268); key("FIN", 269);
        for (int i = 1; i <= 12; i++) key("F" + i, 289 + i);
        for (int i = 0; i <= 9; i++) key("NUM" + i, 320 + i);
        key("NUM_MAS", 334); key("NUM_MENOS", 333); key("NUM_POR", 332); key("NUM_DIV", 331); key("NUM_ENTER", 335);
        key("SHIFT_IZQ", 340); key("CTRL_IZQ", 341); key("ALT_IZQ", 342);
        key("SHIFT_DER", 344); key("CTRL_DER", 345); key("ALT_DER", 346);
    }
    public static List<String> keyNameList() { return new ArrayList<>(KEY_BY_NAME.keySet()); }
    public static int keyCodeOf(String n) { return keyCode(n); }
    public static String[] padNameList() { return PAD_NAMES.clone(); }
    public static int padCodeOf(String n) { return padCode(n); }
    public static String keyName(int k) { String n = NAME_BY_KEY.get(k); return n != null ? n : "TECLA_" + k; }
    static int keyCode(String n) {
        Integer k = KEY_BY_NAME.get(n);
        if (k != null) return k;
        if (n.startsWith("TECLA_")) try { return Integer.parseInt(n.substring(6)); } catch (NumberFormatException e) { }
        return -1;
    }
    /** Teclas fijas del programa, que no se pueden asignar a una accion. */
    public static boolean reservedKey(int k) { return k == 256 || k == 260 || k == 290 || k == 290 + 8 || k == 290 + 9 || k == 290 + 10; } // ESC, F1, F9, F10, F11

    // ---- estado
    static final int[][] defKeys = new int[NA][];
    static final int[][] defPad = new int[NA][2];
    public static final int[][] keys = new int[NA][2];
    public static final int[][] pad = new int[NA][2];
    /** Cursor virtual controlado con la palanca derecha (para no depender del mouse). */
    public static boolean cursorEnabled = true;
    public static int cursorSpeed = 5;                 // 1..10
    public static volatile float curVx, curVy;         // -1..1 (ya con zona muerta)
    public static boolean stickAsDpad = true;
    public static float deadzone = 0.45f;
    static {
        defKeys[Act.IZQUIERDA.ordinal()] = new int[]{'A', 263};
        defKeys[Act.DERECHA.ordinal()] = new int[]{'D', 262};
        defKeys[Act.ARRIBA.ordinal()] = new int[]{'W', 265};
        defKeys[Act.ABAJO.ordinal()] = new int[]{'S', 264};
        defKeys[Act.A.ordinal()] = new int[]{340, 341};   // Shift / Ctrl izquierdos
        defKeys[Act.B.ordinal()] = new int[]{32, -1};      // Espacio
        defKeys[Act.ATRAS.ordinal()] = new int[]{-1, -1};  // ESC siempre actua como "atras" (ver keyEvent)
        defKeys[Act.CLICK.ordinal()] = new int[]{-1, -1};
        defKeys[Act.MENU.ordinal()] = new int[]{'E', -1};
        for (int[] d : defPad) { d[0] = -1; d[1] = -1; }
        defPad[Act.IZQUIERDA.ordinal()][0] = 14; defPad[Act.DERECHA.ordinal()][0] = 12;
        defPad[Act.ARRIBA.ordinal()][0] = 11; defPad[Act.ABAJO.ordinal()][0] = 13;
        defPad[Act.A.ordinal()][0] = 0; defPad[Act.B.ordinal()][0] = 1;
        defPad[Act.ATRAS.ordinal()][0] = 7; defPad[Act.ATRAS.ordinal()][1] = 6;
        defPad[Act.CLICK.ordinal()][0] = 16; defPad[Act.CLICK.ordinal()][1] = 10;
        defPad[Act.MENU.ordinal()][0] = 3;     // Y / triangulo / X de Switch (el boton de arriba)   // RT o clic de la palanca derecha
        resetDefaults();
    }

    public static void resetDefaults() {
        for (int i = 0; i < NA; i++) { keys[i][0] = defKeys[i][0]; keys[i][1] = defKeys[i][1]; pad[i][0] = defPad[i][0]; pad[i][1] = defPad[i][1]; }
        stickAsDpad = true; deadzone = 0.45f; cursorEnabled = true; cursorSpeed = 5;
    }

    // ---- guardado
    private static File file;
    public static void load(File root) {
        file = new File(new File(root, "config"), "controles.txt");
        file.getParentFile().mkdirs();
        Main.hide(file.getParentFile());
        if (!file.exists()) { save(); return; }
        Properties p = new Properties();
        try (Reader r = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)) { p.load(r); }
        catch (IOException e) { System.out.println("[controles] no se pudo leer: " + e); return; }
        for (Act a : Act.values()) {
            String t = p.getProperty("teclado." + a.name());
            if (t != null) {
                int[] k = {-1, -1}; int n = 0;
                for (String s : t.split(",")) { s = s.trim().toUpperCase(); if (s.isEmpty() || s.equals("-")) continue; int c = keyCode(s); if (c > 0 && n < 2) k[n++] = c; }
                keys[a.ordinal()][0] = k[0]; keys[a.ordinal()][1] = k[1];
            }
            String j = p.getProperty("joystick." + a.name());
            if (j != null) {
                int[] q = {-1, -1}; int n = 0;
                for (String x : j.split(",")) { x = x.trim().toUpperCase(); if (x.isEmpty() || x.equals("-")) continue; int c = padCode(x); if (c >= 0 && n < 2) q[n++] = c; }
                pad[a.ordinal()][0] = q[0]; pad[a.ordinal()][1] = q[1];
            }
        }
        String s = p.getProperty("joystick.palanca_como_cruz");
        if (s != null) stickAsDpad = !(s.trim().equalsIgnoreCase("false") || s.trim().equalsIgnoreCase("no"));
        String cu = p.getProperty("joystick.cursor_palanca_derecha");
        if (cu != null) cursorEnabled = !(cu.trim().equalsIgnoreCase("false") || cu.trim().equalsIgnoreCase("no"));
        String cs = p.getProperty("joystick.cursor_velocidad");
        if (cs != null) try { cursorSpeed = Math.max(1, Math.min(10, Integer.parseInt(cs.trim()))); } catch (NumberFormatException e) { }
        String dz = p.getProperty("joystick.zona_muerta");
        if (dz != null) try { deadzone = Math.max(0.1f, Math.min(0.9f, Float.parseFloat(dz.trim()))); } catch (NumberFormatException e) { }
    }

    static int padCode(String n) { for (int i = 0; i < PAD_NAMES.length; i++) if (PAD_NAMES[i].equals(n)) return i; return -1; }
    public static String padName(int b) { return b >= 0 && b < PAD_NAMES.length ? PAD_NAMES[b] : "-"; }

    public static void save() {
        if (file == null) return;
        StringBuilder sb = new StringBuilder();
        sb.append("# Controles de Lost Miner (PC). Se puede editar a mano o desde el juego con F1.\n");
        sb.append("# teclado.<ACCION>=TECLA1,TECLA2   joystick.<ACCION>=BOTON   (vacio = sin asignar)\n");
        sb.append("# Botones de joystick: A B X Y LB RB SELECT START GUIA L3 R3 CRUZ_ARRIBA CRUZ_DERECHA CRUZ_ABAJO CRUZ_IZQUIERDA LT RT\n\n");
        for (Act a : Act.values()) {
            int[] k = keys[a.ordinal()];
            sb.append("teclado.").append(a.name()).append('=');
            boolean first = true;
            for (int c : k) if (c > 0) { if (!first) sb.append(','); sb.append(keyName(c)); first = false; }
            sb.append('\n');
        }
        sb.append('\n');
        sb.append("# joystick.<ACCION>=BOTON1,BOTON2   (START = +, SELECT = -)\n");
        for (Act a : Act.values()) {
            sb.append("joystick.").append(a.name()).append('=');
            boolean f = true;
            for (int c : pad[a.ordinal()]) if (c >= 0) { if (!f) sb.append(','); sb.append(padName(c)); f = false; }
            sb.append('\n');
        }
        sb.append("\n# La palanca izquierda actua como la cruceta\n");
        sb.append("joystick.palanca_como_cruz=").append(stickAsDpad).append('\n');
        sb.append("joystick.zona_muerta=").append(deadzone).append('\n');
        sb.append("\n# Palanca derecha mueve un cursor (como un mouse); el boton CLICK toca la pantalla. Velocidad 1-10\n");
        sb.append("joystick.cursor_palanca_derecha=").append(cursorEnabled).append('\n');
        sb.append("joystick.cursor_velocidad=").append(cursorSpeed).append('\n');
        try (OutputStream o = new FileOutputStream(file)) { o.write(sb.toString().getBytes(StandardCharsets.UTF_8)); }
        catch (IOException e) { System.out.println("[controles] no se pudo guardar: " + e); }
    }

    // ---- asignaciones
    static Act actForKey(int k) {
        for (Act a : Act.values()) { int[] s = keys[a.ordinal()]; if (s[0] == k || s[1] == k) return a; }
        return null;
    }
    static Act actForPad(int b) { for (Act a : Act.values()) { int[] q = pad[a.ordinal()]; if (q[0] == b || q[1] == b) return a; } return null; }
    static boolean isDefaultKey(int k) { for (int[] d : defKeys) if (d[0] == k || d[1] == k) return true; return false; }
    static boolean isDefaultPad(int b) { for (int[] d : defPad) if (d[0] == b || d[1] == b) return true; return false; }

    /** Asigna una tecla a un slot de una accion (le saca la tecla a cualquier otra accion que la tuviera). */
    public static void setKey(Act a, int slot, int k) {
        for (int i = 0; i < NA; i++) for (int j = 0; j < 2; j++) if (keys[i][j] == k) keys[i][j] = -1;
        keys[a.ordinal()][slot] = k;
    }
    public static void setPad(Act a, int slot, int b) {
        for (int i = 0; i < NA; i++) for (int j = 0; j < 2; j++) if (pad[i][j] == b) pad[i][j] = -1;
        pad[a.ordinal()][slot] = b;
    }

    // ---- traduccion de eventos
    @SuppressWarnings("unchecked")
    private static final Set<String>[] held = new Set[NA];
    static { for (int i = 0; i < NA; i++) held[i] = new HashSet<>(); }

    private static void press(Act a, String id, boolean down, Sink s, int src) {
        Set<String> h = held[a.ordinal()];
        NavHook nh = nav;
        if (nh != null && nh.act(a, down, s)) {      // el menu se quedo con el evento; si era un "soltar", limpiar lo apretado
            if (!down && h.remove(id) && h.isEmpty()) s.key(ACTION_UP, a.code, src);
            return;
        }
        if (down) { if (h.add(id) && h.size() == 1) s.key(ACTION_DOWN, a.code, src); }
        else if (h.remove(id) && h.isEmpty()) s.key(ACTION_UP, a.code, src);
    }

    /** Suelta todo lo que este apretado (al abrir el menu de controles, por ejemplo). */
    public static void releaseAll(Sink s) {
        for (Act a : Act.values()) { Set<String> h = held[a.ordinal()]; if (!h.isEmpty()) { h.clear(); s.key(ACTION_UP, a.code, 0x101); } }
        Arrays.fill(padPrev, false); sl = sr = su = sd = false;
    }

    /** Tecla del teclado (codigo GLFW) -> eventos de Android. */
    public static void keyEvent(int glfwKey, boolean down, Sink s) {
        if (glfwKey == 256) { s.key(down ? ACTION_DOWN : ACTION_UP, 4, 0x101); return; }   // ESC = atras (como antes)
        Act a = actForKey(glfwKey);
        if (a != null) { press(a, "k" + glfwKey, down, s, 0x101); return; }
        if (isDefaultKey(glfwKey)) return;                // era de una accion que ahora tiene otra tecla
        int c = legacyKey(glfwKey);
        if (c != 0) s.key(down ? ACTION_DOWN : ACTION_UP, c, 0x101);
    }

    /** Teclas sin asignar que antes ya se le pasaban al juego tal cual (letras, numeros, enter...). */
    static int legacyKey(int k) {
        if (k >= 'A' && k <= 'Z') return 29 + (k - 'A');
        if (k >= '0' && k <= '9') return 7 + (k - '0');
        switch (k) {
            case 257: return 66;    // ENTER
            case 32: return 62;     // SPACE
            case 258: return 61;    // TAB
            case 259: return 67;    // DEL
            case 265: return 19; case 264: return 20; case 263: return 21; case 262: return 22;
            case 340: return 59; case 341: return 113;
            case 291: return 82;    // F2 = MENU (antes F1; F1 ahora abre la config de controles)
            default: return 0;
        }
    }

    private static float curve(float v) {
        float a = Math.abs(v), dz = 0.18f;
        if (a < dz) return 0;
        a = (a - dz) / (1 - dz);
        return Math.signum(v) * a * a;      // curva suave: fino para apuntar, rapido al fondo
    }

    private static final int[] LEGACY_PAD = {96, 97, 99, 100, 102, 103, 109, 108, 0, 0, 0, 19, 22, 20, 21, 0, 0};
    private static final boolean[] padPrev = new boolean[PAD_BUTTONS];
    private static boolean sl, sr, su, sd;
    public static volatile PadListener padListener;
    /** Lo pide el joystick (SELECT+START juntos, o el boton GUIA) para abrir/cerrar el menu de controles. */
    public static volatile boolean menuRequest;

    /** Estado del joystick: btn[0..14] botones GLFW, axes[0..5] ejes GLFW (LT/RT = ejes 4/5, en reposo -1). */
    public static void pad(boolean[] btn, float[] ax, Sink s) {
        boolean[] b = new boolean[PAD_BUTTONS];
        for (int i = 0; i < 15 && i < btn.length; i++) b[i] = btn[i];
        if (ax.length > 5) { b[15] = ax[4] > 0.5f; b[16] = ax[5] > 0.5f; }
        PadListener pl = padListener;
        if ((b[6] && b[7] && !(padPrev[6] && padPrev[7])) || (b[8] && !padPrev[8])) menuRequest = true;
        for (int i = 0; i < PAD_BUTTONS; i++) {
            if (b[i] == padPrev[i]) continue;
            padPrev[i] = b[i];
            if (pl != null && pl.padEdge(i, b[i])) continue;
            Act a = actForPad(i);
            if (a != null) press(a, "p" + i, b[i], s, 0x401);
            else if (!isDefaultPad(i) && LEGACY_PAD[i] != 0) s.key(b[i] ? ACTION_DOWN : ACTION_UP, LEGACY_PAD[i], 0x401);
        }
        if (pl != null) { curVx = curVy = 0; return; }
        if (cursorEnabled && ax.length > 3) {
            curVx = curve(ax[2]); curVy = curve(ax[3]);
        } else { curVx = curVy = 0; }
        if (stickAsDpad && ax.length > 1) {
            float x = ax[0], y = ax[1];
            boolean nl = x < -deadzone, nr = x > deadzone, nu = y < -deadzone, nd = y > deadzone;
            if (nl != sl) { sl = nl; press(Act.IZQUIERDA, "sl", nl, s, 0x401); }
            if (nr != sr) { sr = nr; press(Act.DERECHA, "sr", nr, s, 0x401); }
            if (nu != su) { su = nu; press(Act.ARRIBA, "su", nu, s, 0x401); }
            if (nd != sd) { sd = nd; press(Act.ABAJO, "sd", nd, s, 0x401); }
        }
    }
}
