package desktop;

import java.io.*;
import javax.swing.JOptionPane;

/** game-updates.exe: cargar una version nueva del APK/XAPK conservando partidas, ajustes y mods. */
public class UpdaterApp {
    public static void main(String[] args) throws Exception {
        File root = Main.resolveRoot(); Main.rootDir = root;
        System.setProperty("java.awt.headless", "false");
        try { PrintStream log = new PrintStream(new FileOutputStream(new File(root, "registro-updates.log")), true, "UTF-8"); System.setOut(log); System.setErr(log); } catch (Exception e) { }
        try {
            if (!Convert.imported(root)) {
                JOptionPane.showMessageDialog(null, "Todavia no hay ninguna version convertida.\nPrimero abri LM-Launcher.exe.", "Game updates", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(null, "Version actual: " + Convert.describe(root) + ".\nElegi el APK o XAPK de la version nueva.\nTus partidas, ajustes y mods se conservan.", "Game updates", JOptionPane.INFORMATION_MESSAGE);
            File pkg = ApkPicker.pick();
            if (pkg == null) return;
            if (!pkg.isFile()) { Main.fatal("No existe el archivo:\n" + pkg); return; }
            Convert.convertir(pkg, root);
            Splash.close();
            int r = JOptionPane.showConfirmDialog(null, "Actualizado a la version " + Convert.versionName(root) + ".\nLa version anterior quedo en game-archives-anterior (la podes borrar cuando confirmes que anda).\n\nQueres abrir el juego ahora?", "Game updates", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) Convert.jugar(root);
        } catch (Throwable t) {
            t.printStackTrace(); Splash.close();
            Main.fatal("No se pudo actualizar:\n" + t + "\n\nTu version anterior sigue intacta. Mas detalles en registro-updates.log");
        } finally { System.exit(0); }
    }
}
