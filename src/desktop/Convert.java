package desktop;

import java.io.File;
import java.util.Properties;

/** Convierte un APK/XAPK en game-archives (una sola vez) y actualiza a una version nueva conservando partidas y mods. */
public final class Convert {
    private Convert() {}

    public static File gdir(File root) { return new File(root, "game-archives"); }
    public static boolean imported(File root) { return new File(gdir(root), ".imported").exists(); }

    static Properties manifest(File gdir) {
        Properties p = new Properties();
        try (java.io.InputStream in = new java.io.FileInputStream(new File(gdir, "manifest.properties"))) { p.load(in); } catch (Exception e) { }
        return p;
    }

    public static int versionCode(File root) {
        try { return Integer.parseInt(manifest(gdir(root)).getProperty("versionCode", "0")); } catch (Exception e) { return 0; }
    }
    public static String versionName(File root) { return manifest(gdir(root)).getProperty("versionName", "?"); }

    /** Lee versionCode/versionName/package de un paquete sin convertirlo (solo para avisar al usuario). */
    public static String describe(File root) {
        return imported(root) ? "version " + versionName(root) + " (codigo " + versionCode(root) + ")" : "ninguna";
    }

    /**
     * Convierte src (.apk/.xapk) en root/game-archives. Si ya habia una version, conserva las partidas (saves)
     * y deja la anterior en game-archives-anterior por si algo sale mal.
     */
    public static void convertir(File src, File root) throws Exception {
        File gdir = gdir(root), tmp = new File(root, "game-archives.nuevo"), x = new File(root, "game-archives.tmp");
        Main.deleteTree(tmp); Main.deleteTree(x);
        File apk = ApkSource.resolve(src, x);
        Splash.step(1);
        try { Importer.run(apk, tmp, Main.core("tools"), Splash::step); }
        catch (Throwable t) { Main.deleteTree(tmp); Main.deleteTree(x); throw t; }
        Main.deleteTree(x);
        if (new File(gdir, ".imported").exists()) {
            String a = manifest(gdir).getProperty("package", ""), b = manifest(tmp).getProperty("package", "");
            if (!a.isEmpty() && !b.isEmpty() && !a.equals(b)) { Main.deleteTree(tmp); throw new IllegalStateException("Ese archivo es de otro juego (" + b + "), no de " + a); }
            File sv = new File(gdir, "saves");
            if (sv.isDirectory()) { Main.deleteTree(new File(tmp, "saves")); java.nio.file.Files.move(sv.toPath(), new File(tmp, "saves").toPath()); }
            File bk = new File(root, "game-archives-anterior");
            Main.deleteTree(bk);
            java.nio.file.Files.move(gdir.toPath(), bk.toPath());
        }
        java.nio.file.Files.move(tmp.toPath(), gdir.toPath());
    }

    /** Abre LM-Launcher.exe (convertir el APK) y termina. */
    public static void launcher(File root) {
        try { new ProcessBuilder(new File(root, "LM-Launcher.exe").getAbsolutePath()).directory(root).start(); }
        catch (Exception e) { Main.fatal("No pude abrir LM-Launcher.exe: " + e); }
    }

    /** Abre LM.exe (el juego) y termina. */
    public static void jugar(File root) {
        try { new ProcessBuilder(new File(root, "LM.exe").getAbsolutePath()).directory(root).start(); }
        catch (Exception e) { Main.fatal("No pude abrir LM.exe: " + e); }
    }
}
