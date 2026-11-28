package desktop;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/** Ajustes generales leidos de config/ajustes.txt (se crea la primera vez, con comentarios). */
public final class Config {
    private static final Properties P = new Properties();
    private static final String TEMPLATE =
        "# Ajustes de Lost Miner (PC). Edita los valores y volve a abrir el juego.\n" +
        "\n" +
        "# Tamano inicial de la ventana (en pixeles)\n" +
        "ventana.ancho=1280\n" +
        "ventana.alto=720\n" +
        "# Arrancar en pantalla completa (tambien se cambia con F11 dentro del juego)\n" +
        "ventana.pantalla_completa=false\n" +
        "\n" +
        "# Como se adapta la imagen a la ventana:\n" +
        "#   ajustar = mantiene la proporcion y deja barras negras si hace falta\n" +
        "#   entero  = igual, pero solo con multiplos enteros (pixeles nitidos)\n" +
        "#   estirar = llena toda la ventana (puede deformar)\n" +
        "pantalla.modo=ajustar\n" +
        "# suave = interpolado, nitido = pixeles marcados\n" +
        "pantalla.filtro=suave\n" +
        "# Resolucion interna del juego: 'auto' = el tamano de la ventana al abrir.\n" +
        "# Poner por ejemplo 960x540 hace que el juego dibuje menos pixeles (mas rapido en PCs lentas).\n" +
        "pantalla.resolucion_interna=auto\n" +
        "pantalla.vsync=true\n" +
        "\n" +
        "# Sonido\n" +
        "sonido.activo=true\n" +
        "# volumen general 0-100\n" +
        "sonido.volumen=100\n" +
        "\n" +
        "# Limite de FPS (0 = sin limite; con vsync el monitor ya limita). Ej: 30, 45, 60\n" +
        "pantalla.fps_max=0\n" +
        "\n" +
        "# Juego: premium desbloqueado (sin anuncios, skins, opciones) y videos con recompensa instantaneos (ruleta, lucky, monedas)\n" +
        "juego.premium=true\n" +
        "juego.videos_gratis=true\n" +
        "juego.monedas_por_video=10\n" +
        "# Avisar al juego que hay internet (puede mostrar pantallas de conexion). Dejar en false salvo que haga falta\n" +
        "juego.hasnet=false\n" +
        "\n" +
        "# Joystick: iconos de los botones en los menus (auto, xbox, ps, switch)\n" +
        "joystick.iconos=auto\n" +
        "# true = dibuja un contorno fino en cada boton que se detecta en los menus (para diagnosticar)\n" +
        "joystick.depurar_botones=false\n" +
        "# Idioma del juego: auto (el de tu PC), en, es, pt, ru, o juego (el que guarde el propio juego)\n" +
        "idioma=auto\n" +
        "# Recuadro \"CONTROLES\" en los menus del juego (los controles se configuran en LM-Config.exe)\n" +
        "pantalla.mostrar_guias=false\n" +
        "# Puntero del joystick: cruz (la de Lost Miner) o flecha\n" +
        "puntero.estilo=cruz\n" +
        "# true = el puntero se ve siempre, aunque no se detecte un mando. Imagen propia: pone el nombre de un .png de la carpeta punteros\n" +
        "puntero.siempre=true\n";

    private static File cfgFile;
    private static final java.util.Map<String, String> changed = new java.util.LinkedHashMap<>();

    private Config() {}

    public static void set(String k, String v) { P.setProperty(k, v); changed.put(k, v); }

    /** Guarda los valores cambiados con set() conservando los comentarios y el orden del archivo. */
    public static void save() {
        if (cfgFile == null || changed.isEmpty()) return;
        try {
            java.util.List<String> lines = new java.util.ArrayList<>(java.nio.file.Files.readAllLines(cfgFile.toPath(), StandardCharsets.UTF_8));
            java.util.Set<String> done = new java.util.HashSet<>();
            for (int i = 0; i < lines.size(); i++) {
                String l = lines.get(i);
                if (l.startsWith("#") || !l.contains("=")) continue;
                String k = l.substring(0, l.indexOf('=')).trim();
                if (changed.containsKey(k)) { lines.set(i, k + "=" + changed.get(k)); done.add(k); }
            }
            boolean head = false;
            for (java.util.Map.Entry<String, String> e : changed.entrySet()) if (!done.contains(e.getKey())) {
                if (!head) { lines.add(""); lines.add("# agregado por LM-Config"); head = true; }
                lines.add(e.getKey() + "=" + e.getValue());
            }
            java.nio.file.Files.write(cfgFile.toPath(), lines, StandardCharsets.UTF_8);
            changed.clear();
        } catch (IOException e) { System.out.println("[config] no se pudo guardar: " + e); }
    }

    public static void load(File root) {
        File dir = new File(root, "config");
        dir.mkdirs();
        File f = new File(dir, "ajustes.txt");
        Main.hide(dir);
        cfgFile = f;
        try {
            if (!f.exists()) try (OutputStream o = new FileOutputStream(f)) { o.write(TEMPLATE.getBytes(StandardCharsets.UTF_8)); }
            try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) { P.load(r); }
        } catch (IOException e) { System.out.println("[config] no se pudo leer " + f + ": " + e); }
    }

    public static String get(String k, String d) { String v = P.getProperty(k); return v == null ? d : v.trim(); }
    /** Idioma forzado para el juego (0 ingles, 1 portugues, 2 ruso, 3 espanol) o -1 para dejar lo que guarde el juego. */
    public static int idioma() {
        String v = get("idioma", "auto").toLowerCase();
        if (v.equals("auto")) {
            String l = java.util.Locale.getDefault().getLanguage();
            return l.equals("es") ? 3 : l.equals("pt") ? 1 : l.equals("ru") ? 2 : 0;
        }
        switch (v) { case "en": return 0; case "pt": return 1; case "ru": return 2; case "es": return 3; default: return -1; }
    }
    public static int getInt(String k, int d) { try { return Integer.parseInt(get(k, "" + d)); } catch (NumberFormatException e) { return d; } }
    public static boolean getBool(String k, boolean d) {
        String v = get(k, d ? "true" : "false").toLowerCase();
        return v.equals("true") || v.equals("si") || v.equals("sí") || v.equals("1") || v.equals("yes");
    }
}
