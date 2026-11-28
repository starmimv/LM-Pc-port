package desktop;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Carpeta mods/: cada subcarpeta es un mod con un mod.properties.
 *   activo=true|false
 *   ocultar_controles=true   -> no dibuja los controles tactiles en pantalla (siguen andando teclado/joystick/mouse)
 *   mods/<nombre>/assets/... -> archivos que reemplazan a los del juego (texturas, sonidos, textos)
 */
public final class Mods {
    /** Leido por el codigo del juego parcheado (MRenderer.blitControls*). */
    public static volatile boolean hideControls = false;

    private static final List<File> assetDirs = new ArrayList<>();

    private Mods() {}

    public static void load(File root) {
        File dir = new File(root, "mods");
        dir.mkdirs();
        try { createSamples(dir); } catch (IOException e) { System.out.println("[mods] " + e); }
        File[] subs = dir.listFiles(File::isDirectory);
        if (subs == null) return;
        Arrays.sort(subs);
        for (File s : subs) {
            File pf = new File(s, "mod.properties");
            if (!pf.exists()) continue;
            Properties p = new Properties();
            try (Reader r = new InputStreamReader(new FileInputStream(pf), StandardCharsets.UTF_8)) { p.load(r); }
            catch (IOException e) { System.out.println("[mods] no se pudo leer " + pf); continue; }
            boolean on = bool(p.getProperty("activo"), false);
            System.out.println("[mods] " + s.getName() + (on ? "  ACTIVO" : "  (desactivado)"));
            if (!on) continue;
            if (bool(p.getProperty("ocultar_controles"), false)) hideControls = true;
            File as = new File(s, "assets");
            if (as.isDirectory()) assetDirs.add(as);
        }
    }

    private static boolean bool(String v, boolean d) {
        if (v == null) return d;
        v = v.trim().toLowerCase();
        return v.equals("true") || v.equals("si") || v.equals("sí") || v.equals("1") || v.equals("yes");
    }

    /** Archivo de un mod que reemplaza al asset del juego, o null. */
    public static File assetOverride(String path) {
        if (assetDirs.isEmpty() || path == null) return null;
        for (int i = assetDirs.size() - 1; i >= 0; i--) {
            File f = new File(assetDirs.get(i), path);
            if (f.isFile()) return f;
        }
        return null;
    }

    private static void write(File f, String text) throws IOException {
        try (OutputStream o = new FileOutputStream(f)) { o.write(text.getBytes(StandardCharsets.UTF_8)); }
    }

    private static void createSamples(File dir) throws IOException {
        File readme = new File(dir, "LEEME.txt");
        if (!readme.exists()) write(readme,
            "MODS de Lost Miner (PC)\n" +
            "=======================\n" +
            "Cada subcarpeta de esta carpeta es un mod. Dentro necesita un archivo mod.properties:\n\n" +
            "    activo=true            (true = se aplica, false = se ignora)\n" +
            "    ocultar_controles=true (opcional: oculta los botones tactiles de la pantalla)\n\n" +
            "Para reemplazar archivos del juego (texturas, sonidos...), crea dentro del mod una carpeta\n" +
            "assets/ con la misma estructura que los assets del APK. Si el archivo existe ahi, se usa ese.\n\n" +
            "Dentro del juego, F9 oculta/muestra los controles tactiles sin tocar nada.\n");
        File sample = new File(dir, "ocultar_controles");
        if (!sample.exists() && !new File(dir, ".muestras").exists()) {
            sample.mkdirs();
            write(new File(sample, "mod.properties"),
                "nombre=Ocultar controles tactiles\n" +
                "# Pone activo=true para que los botones en pantalla no se dibujen al abrir el juego\n" +
                "activo=false\n" +
                "ocultar_controles=true\n");
            write(new File(dir, ".muestras"), "ya se crearon las muestras\n");
        }
    }
}
