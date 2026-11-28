package desktop;

import android.app.Activity;
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.*;

/** Lanzador: lee un .apk de la carpeta roms/, lo importa la primera vez y lo ejecuta. */
public class Main {
    public static final String VERSION = "Compilacion parche beta V0.0.7";
    /** true cuando corre como LostMiner.exe (jpackage): sin consola, con registro.log y ventanitas de aviso. */
    static boolean exeMode;
    /** Carpeta del juego (donde estan config/, roms/, glifos/...). */
    public static File rootDir;

    /** Carpeta donde esta LM.exe (o la del proyecto cuando se corre con run.bat). */
    public static File resolveRoot() {
        String ap = System.getProperty("jpackage.app-path");
        return ap != null && !ap.isEmpty() ? new File(ap).getAbsoluteFile().getParentFile() : new File(System.getProperty("user.dir"));
    }

    /** Oculta una carpeta en Windows (config) para que la carpeta del juego quede limpia. */
    public static void hide(File f) {
        try { java.nio.file.Files.setAttribute(f.toPath(), "dos:hidden", true); } catch (Throwable t) { }
    }

    /** Archivos internos (tools, patches, glifos): en core/ si existe (version con exe), si no junto al programa. */
    public static File core(String name) {
        File c = new File(new File(rootDir, "app/core"), name);       // version con .exe (carpeta app oculta)
        if (c.exists()) return c;
        c = new File(new File(rootDir, "core"), name);
        return c.exists() ? c : new File(rootDir, name);
    }

    public static void main(String[] args) throws Exception {
        String appPath = System.getProperty("jpackage.app-path");
        exeMode = appPath != null && !appPath.isEmpty();
        File root = resolveRoot();
        System.setProperty("java.awt.headless", Boolean.getBoolean("lm.headless") ? "true" : "false");
        if (exeMode) {
            try {
                java.io.PrintStream log = new java.io.PrintStream(new java.io.FileOutputStream(new File(root, "registro.log")), true, "UTF-8");
                System.setOut(log); System.setErr(log);
            } catch (Exception e) { }
        }
        try { run(args, root); }
        catch (Throwable t) {
            t.printStackTrace();
            Splash.close();
            fatal("Lost Miner no pudo iniciar:\n" + t + "\n\nMas detalles en registro.log (carpeta del juego).");
        }
    }

    /** Aviso de error: ventana en modo exe, consola en modo normal. */
    static void fatal(String msg) {
        System.out.println(msg);
        if (java.awt.GraphicsEnvironment.isHeadless()) return;
        try { javax.swing.JOptionPane.showMessageDialog(null, msg, "Lost Miner", javax.swing.JOptionPane.ERROR_MESSAGE); } catch (Throwable e) { }
    }

    static void deleteTree(File f) {
        File[] c = f.listFiles();
        if (c != null) for (File x : c) deleteTree(x);
        f.delete();
    }

    static void run(String[] args, File root) throws Exception {
        rootDir = root;
        File gdir = new File(root, "game-archives"), tools = core("tools");
        System.out.println("[version] " + VERSION);
        Config.load(root); Mods.load(root); Controls.load(root);
        Env.width = Math.max(320, Config.getInt("ventana.ancho", 1280));
        Env.height = Math.max(240, Config.getInt("ventana.alto", 720));
        desktop.audio.Mixer.enabled = Config.getBool("sonido.activo", true);
        desktop.audio.Mixer.master = Math.max(0, Math.min(100, Config.getInt("sonido.volumen", 100))) / 100f;
        String apkArg = null;
        for (int i = 0; i < args.length - 1; i++) {
            if (args[i].equals("--size")) { String[] wh = args[i + 1].split("x"); Env.width = Integer.parseInt(wh[0]); Env.height = Integer.parseInt(wh[1]); }
            if (args[i].equals("--apk") || args[i].equals("--rom")) apkArg = args[i + 1];
        }
        // migracion de versiones anteriores: games/<juego>/ -> game-archives/ (y las partidas de data/<juego>/)
        if (!new File(gdir, ".imported").exists()) {
            File[] old = new File(root, "games").listFiles((d, n) -> new File(d, n + "/.imported").exists());
            if (old != null && old.length > 0) {
                Arrays.sort(old);
                System.out.println("[migrar] " + old[0] + " -> " + gdir);
                if (gdir.exists()) gdir.delete();
                try {
                    java.nio.file.Files.move(old[0].toPath(), gdir.toPath());
                    File sv = new File(root, "data/" + old[0].getName());
                    if (sv.isDirectory() && !new File(gdir, "saves").exists()) java.nio.file.Files.move(sv.toPath(), new File(gdir, "saves").toPath());
                } catch (Exception e) { System.out.println("[migrar] no se pudo mover: " + e); }
            }
        }
        if (!new File(gdir, ".imported").exists()) {
            // primera vez: si existe LM-Launcher.exe, es el que convierte el APK/XAPK
            File lau = new File(root, "LM-Launcher.exe");
            if (exeMode && apkArg == null && lau.isFile()) { Convert.launcher(root); return; }
            File apk = apkArg != null ? new File(apkArg) : null;
            if (apk == null) {
                File[] apks = new File(root, "roms").listFiles((d, n) -> n.toLowerCase().endsWith(".apk"));
                if (apks != null && apks.length > 0) { Arrays.sort(apks); apk = apks[0]; }
            }
            if (apk == null) {
                if (java.awt.GraphicsEnvironment.isHeadless()) { fatal("Falta el APK. Usa:  --apk ruta\\lostminer.apk"); return; }
                apk = ApkPicker.pick();
                if (apk == null) return;          // cerro la ventana
            }
            if (!apk.isFile()) { fatal("No existe el archivo:\n" + apk); return; }
            Splash.step(1);
            try { Importer.run(ApkSource.resolve(apk, new File(root, "game-archives.tmp")), gdir, tools, Splash::step); }
            catch (Throwable t) {
                // dejar la carpeta limpia para reintentar
                deleteTree(gdir);
                throw t;
            }
        }
        Splash.step(3);

        Properties mp = new Properties();
        try (java.io.InputStream in = new java.io.FileInputStream(new File(gdir, "manifest.properties"))) { mp.load(in); }
        Env.gameDir = gdir;
        Env.assets = new File(gdir, "assets");
        Env.res = new File(gdir, "res");
        Env.data = new File(gdir, "saves");
        Env.pkg = mp.getProperty("package", "game");
        Env.versionName = mp.getProperty("versionName", "");
        try { Env.versionCode = Integer.parseInt(mp.getProperty("versionCode", "0")); } catch (NumberFormatException e) { }
        File arsc = new File(gdir, "resources.arsc");
        if (arsc.exists()) Env.arsc = Arsc.parse(java.nio.file.Files.readAllBytes(arsc.toPath()));
        String mainClass = mp.getProperty("main", "");
        if (mainClass.isEmpty()) throw new IllegalStateException("No se encontro la actividad principal en el manifest");

        List<URL> urls = new ArrayList<>();
        // Reemplazos sin Firebase/anuncios/compras: van PRIMERO para tapar a las clases originales
        File[] sh = core("patches").listFiles((d, n) -> n.endsWith(".jar"));
        if (sh != null) for (File j : sh) urls.add(j.toURI().toURL());
        File[] jars = gdir.listFiles((d, n) -> n.endsWith(".jar"));
        if (jars != null) { Arrays.sort(jars); for (File j : jars) urls.add(j.toURI().toURL()); }
        urls.add(new File(gdir, "resources").toURI().toURL());
        Env.gameLoader = new GameLoader(urls.toArray(new URL[0]), Main.class.getClassLoader());

        Thread steps = new Thread(() -> {
            try { Thread.sleep(15000); } catch (InterruptedException e) { return; }
            ClassLoader L = Env.gameLoader;
            String[][] st = {
                {"com.fsilva.marcelo.lostminer.utils.Locks", "init"},
                {"com.fsilva.marcelo.lostminer.utils.ManejaEfeitos", "getInstance+init"},
                {"com.fsilva.marcelo.lostminer.globalvalues.GameConfigs", "initEvento"},
                {"other.plustoo.Device", "init"},
                {"com.fsilva.marcelo.lostminer.droidstuff.Textos", "init"},
                {"other.playservices.LeaderBoardsAux", "init"},
                {"other.plustoo.Processo", "isIntegrity"},
                {"com.fsilva.marcelo.lostminer.utils.SDManage", "init"},
                {"other.plustoo.Device", "getAB"},
            };
            System.out.println("\n[pasos] repitiendo los pasos de inicialAll para ver cual falla...");
            for (String[] x : st) {
                try {
                    Class<?> c = Class.forName(x[0], true, L);
                    if (x[1].equals("getInstance+init")) { Object o = c.getMethod("getInstance").invoke(null); o.getClass().getMethod("init").invoke(o); }
                    else if (x[1].equals("isIntegrity")) c.getMethod("isIntegrity", boolean.class).invoke(null, true);
                    else if (x[1].equals("init") && x[0].endsWith("SDManage")) {
                        Class<?> lm = Class.forName("com.fsilva.marcelo.lostminer.LostMiner", false, L);
                        java.lang.reflect.Field f = lm.getDeclaredField("verCode"); f.setAccessible(true);
                        c.getMethod("init", int.class, int.class).invoke(null, -1, f.get(Env.activity));
                    } else c.getMethod(x[1]).invoke(null);
                    System.out.println("[pasos] OK   " + x[0] + "." + x[1]);
                } catch (Throwable t) {
                    Throwable r = t.getCause() != null ? t.getCause() : t;
                    System.out.println("[pasos] FALLA " + x[0] + "." + x[1] + " -> " + r);
                    r.printStackTrace(System.out);
                    break;
                }
            }
        }, "pasos");
        steps.setDaemon(true); steps.start();
        Thread dbg = new Thread(() -> {
            for (int t = 0; t < 4; t++) {
                try { Thread.sleep(t == 0 ? 20000 : 30000); } catch (InterruptedException e) { return; }
                StringBuilder sb = new StringBuilder("\n[diag] ===== t+" + (t == 0 ? 20 : 20 + 30 * t) + "s =====\n");
                try {
                    Class<?> m = Class.forName("com.fsilva.marcelo.lostminer.menus.ManagerMenusOffGame", false, Env.gameLoader);
                    sb.append("[diag] ManagerMenusOffGame.SHOWED=").append(m.getField("SHOWED").get(null)).append("\n");
                } catch (Throwable e) { sb.append("[diag] SHOWED: ").append(e).append("\n"); }
                try {
                    Class<?> cc = Class.forName("com.fsilva.marcelo.lostminer.utils.ClassContainer", false, Env.gameLoader);
                    Object r = cc.getField("renderer").get(null);
                    java.lang.reflect.Field f = r.getClass().getDeclaredField("loadResources"); f.setAccessible(true);
                    sb.append("[diag] renderer.loadResources=").append(f.get(r) != null ? "OK" : "NULL").append("\n");
                } catch (Throwable e) { sb.append("[diag] renderer: ").append(e).append("\n"); }
                for (java.util.Map.Entry<Thread, StackTraceElement[]> en : Thread.getAllStackTraces().entrySet()) {
                    String n = en.getKey().getName();
                    if (!(n.equals("GLThread") || n.equals("UI") || n.startsWith("Thread-") || n.equals("main") || n.contains("Loader") || n.contains("jPCT"))) continue;
                    sb.append("[diag] hilo ").append(n).append(":\n");
                    int k = 0; for (StackTraceElement e : en.getValue()) { if (k++ > 14) break; sb.append("    at ").append(e).append("\n"); }
                }
                System.out.println(sb);
            }
        }, "diag");
        dbg.setDaemon(true); dbg.start();
        Thread ui = new Thread(Env::uiLoop, "UI");
        ui.setDaemon(true);
        ui.start();
        while (Env.uiThread == null) Thread.sleep(5);
        final String mc = mainClass;
        Env.runOnUi(() -> {
            try {
                Thread.currentThread().setContextClassLoader(Env.gameLoader);
                Class<?> c = Class.forName(mc, true, Env.gameLoader);
                Activity a = (Activity) c.getDeclaredConstructor().newInstance();
                Env.activity = a;
                a.desktopLaunch();
            } catch (Throwable t) { t.printStackTrace(); }
        });
    }
}
