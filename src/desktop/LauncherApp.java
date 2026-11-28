package desktop;

import java.io.*;
import javax.swing.JOptionPane;

/** LM-Launcher.exe: decompila y recompila el APK/XAPK de Lost Miner dentro de game-archives (una sola vez). */
public class LauncherApp {
    public static void main(String[] args) throws Exception {
        File root = Main.resolveRoot(); Main.rootDir = root;
        System.setProperty("java.awt.headless", "false");
        try { PrintStream log = new PrintStream(new FileOutputStream(new File(root, "registro-launcher.log")), true, "UTF-8"); System.setOut(log); System.setErr(log); } catch (Exception e) { }
        try {
            if (Convert.imported(root)) {
                int r = JOptionPane.showConfirmDialog(null, "El juego ya esta convertido: " + Convert.describe(root) + ".\n\nQueres volver a convertirlo desde un APK/XAPK?\n(tus partidas se conservan)\n\nPara una version nueva tambien podes usar game-updates.exe.", "LM Launcher", JOptionPane.YES_NO_OPTION);
                if (r != JOptionPane.YES_OPTION) return;
            }
            File pkg = ApkPicker.pick();
            if (pkg == null) return;
            if (!pkg.isFile()) { Main.fatal("No existe el archivo:\n" + pkg); return; }
            Convert.convertir(pkg, root);
            Splash.close();
            int r = JOptionPane.showConfirmDialog(null, "Listo: el juego quedo convertido en game-archives.\nQueres abrirlo ahora?", "LM Launcher", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) Convert.jugar(root);
        } catch (Throwable t) {
            t.printStackTrace(); Splash.close();
            Main.fatal("No se pudo convertir el APK:\n" + t + "\n\nMas detalles en registro-launcher.log");
        } finally { System.exit(0); }
    }
}
