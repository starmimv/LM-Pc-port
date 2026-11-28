package desktop;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

/** Ventana de la primera vez: arrastrar el .apk de Lost Miner o hacer clic para elegirlo. */
public final class ApkPicker {
    private static volatile File chosen;

    private ApkPicker() {}

    /** Devuelve el .apk elegido o null si se cerro la ventana. */
    public static File pick() throws Exception {
        final CountDownLatch done = new CountDownLatch(1);
        SwingUtilities.invokeAndWait(() -> {
            final JFrame f = new JFrame("Lost Miner PC Port");
            final JPanel zone = new JPanel() {
                boolean hover;
                { addMouseListener(new MouseAdapter() {
                    @Override public void mouseClicked(MouseEvent e) { choose(f, done); }
                    @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                    @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
                }); setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); }
                @Override protected void paintComponent(Graphics g0) {
                    Graphics2D g = (Graphics2D) g0;
                    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g.setColor(new Color(24, 26, 34)); g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(hover ? new Color(255, 210, 70) : new Color(120, 125, 150));
                    g.setStroke(new BasicStroke(3f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{12f, 8f}, 0f));
                    g.drawRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 24, 24);
                    g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 26)); g.setColor(Color.WHITE);
                    drawCentered(g, "Arrastra aca el archivo .apk o .xapk", getHeight() / 2 - 14);
                    g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18)); g.setColor(new Color(190, 195, 215));
                    drawCentered(g, "o hace clic para seleccionarlo", getHeight() / 2 + 20);
                    g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13)); g.setColor(new Color(130, 135, 155));
                    drawCentered(g, "Solo se hace una vez: queda convertido en la carpeta game-archives", getHeight() - 34);
                }
                private void drawCentered(Graphics2D g, String t, int y) { g.drawString(t, (getWidth() - g.getFontMetrics().stringWidth(t)) / 2, y); }
            };
            zone.setTransferHandler(new TransferHandler() {
                @Override public boolean canImport(TransferSupport s) { return s.isDataFlavorSupported(DataFlavor.javaFileListFlavor); }
                @Override @SuppressWarnings("unchecked") public boolean importData(TransferSupport s) {
                    try {
                        List<File> l = (List<File>) s.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                        for (File x : l) if (ApkSource.accepts(x.getName())) { chosen = x; f.dispose(); done.countDown(); return true; }
                        JOptionPane.showMessageDialog(f, "Ese archivo no es un .apk ni un .xapk", "Lost Miner", JOptionPane.WARNING_MESSAGE);
                    } catch (Exception e) { e.printStackTrace(); }
                    return false;
                }
            });
            f.setContentPane(zone);
            f.setSize(560, 320);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            f.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override public void windowClosing(java.awt.event.WindowEvent e) { f.dispose(); done.countDown(); }
            });
            f.setVisible(true);
        });
        done.await();
        return chosen;
    }

    private static void choose(JFrame f, CountDownLatch done) {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Elegi el APK o XAPK de Lost Miner");
        fc.setFileFilter(new FileNameExtensionFilter("APK / XAPK de Android", "apk", "xapk", "apks", "apkm"));
        if (fc.showOpenDialog(f) == JFileChooser.APPROVE_OPTION) { chosen = fc.getSelectedFile(); f.dispose(); done.countDown(); }
    }
}
