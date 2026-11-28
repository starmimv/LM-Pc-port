package desktop;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.List;
import javax.swing.*;

/** LM-Config.exe: configurar pantalla, FPS, sonido, controles, joystick, juego y mods sin abrir el juego. */
public final class ConfigApp {
    private static File root;
    private static final Controls.Act[] ACTS = Controls.Act.values();

    // pantalla
    static JSpinner anchoS, altoS; static JCheckBox completa, vsync;
    static JComboBox<String> modo, filtro, interna, fps;
    // sonido
    static JCheckBox sonido; static JSlider volumen;
    // controles
    static final JButton[][] keyBtns = new JButton[ACTS.length][2];
    static final JComboBox<String>[][] padCombos = new JComboBox[ACTS.length][2];
    static JCheckBox palanca, cursor; static JSlider zona, velCursor; static JComboBox<String> iconos, estilo; static JLabel punteroVista;
    // juego
    static JCheckBox premium, videos, hasnet; static JSpinner monedas; static JComboBox<String> idioma;
    static final String[] IDIOMA_VAL = {"auto", "en", "es", "pt", "ru", "juego"};
    static final String[] IDIOMA_TXT = {"Automatico (idioma de tu PC)", "Ingles", "Espanol", "Portugues", "Ruso", "El que guarde el juego"};
    // mods
    static final Map<File, JCheckBox> modBoxes = new LinkedHashMap<>();

    public static void main(String[] args) throws Exception {
        root = Main.resolveRoot();
        Main.rootDir = root;
        System.setProperty("java.awt.headless", "false");
        if (System.getProperty("jpackage.app-path") != null) {
            try { PrintStream log = new PrintStream(new FileOutputStream(new File(root, "registro-config.log")), true, "UTF-8"); System.setOut(log); System.setErr(log); } catch (Exception e) { }
        }
        Config.load(root); Controls.load(root);
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) { }
        SwingUtilities.invokeLater(ConfigApp::build);
    }

    private static JPanel form() { JPanel p = new JPanel(new GridBagLayout()); p.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16)); return p; }
    private static int row;
    private static void add(JPanel p, String label, JComponent c) {
        GridBagConstraints g = new GridBagConstraints(); g.gridy = row++; g.insets = new Insets(5, 4, 5, 8); g.anchor = GridBagConstraints.WEST;
        g.gridx = 0; p.add(new JLabel(label), g);
        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1; p.add(c, g);
    }
    private static void note(JPanel p, String t) {
        GridBagConstraints g = new GridBagConstraints(); g.gridy = row++; g.gridx = 0; g.gridwidth = 2; g.insets = new Insets(10, 4, 2, 4); g.anchor = GridBagConstraints.WEST; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        JLabel l = new JLabel("<html><body style='width:520px'><i>" + t + "</i></body></html>"); l.setForeground(Color.GRAY); p.add(l, g);
    }
    private static void filler(JPanel p) { GridBagConstraints g = new GridBagConstraints(); g.gridy = row++; g.weighty = 1; g.gridx = 0; g.gridwidth = 2; p.add(Box.createVerticalGlue(), g); }

    private static void build() {
        JFrame f = new JFrame("LM-Config  -  Lost Miner PC Port");
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Pantalla", tabPantalla());
        tabs.addTab("Sonido", tabSonido());
        tabs.addTab("Teclado", tabTeclado());
        tabs.addTab("Joystick", tabJoystick());
        tabs.addTab("Juego", tabJuego());
        tabs.addTab("Mods", tabMods());
        JButton save = new JButton("Guardar"), play = new JButton("Guardar y jugar"), close = new JButton("Cerrar"), reset = new JButton("Restaurar controles");
        save.addActionListener(e -> { if (guardar()) JOptionPane.showMessageDialog(f, "Guardado. Los cambios se aplican la proxima vez que abras el juego."); });
        play.addActionListener(e -> { if (guardar()) { jugar(); System.exit(0); } });
        close.addActionListener(e -> System.exit(0));
        reset.addActionListener(e -> { Controls.resetDefaults(); refrescarControles(); });
        JPanel bot = new JPanel(new FlowLayout(FlowLayout.RIGHT)); bot.add(reset); bot.add(save); bot.add(play); bot.add(close);
        f.add(tabs, BorderLayout.CENTER); f.add(bot, BorderLayout.SOUTH);
        f.setSize(760, 720); f.setLocationRelativeTo(null); f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); f.setVisible(true);
    }

    // ------------------------------------------------------------------ pestanas
    private static JComponent tabPantalla() {
        row = 0; JPanel p = form();
        anchoS = new JSpinner(new SpinnerNumberModel(Config.getInt("ventana.ancho", 1280), 320, 7680, 10));
        altoS = new JSpinner(new SpinnerNumberModel(Config.getInt("ventana.alto", 720), 240, 4320, 10));
        completa = new JCheckBox("Abrir en pantalla completa (F11 dentro del juego)", Config.getBool("ventana.pantalla_completa", false));
        modo = new JComboBox<>(new String[]{"ajustar", "entero", "estirar"}); modo.setSelectedItem(Config.get("pantalla.modo", "ajustar"));
        filtro = new JComboBox<>(new String[]{"suave", "nitido"}); filtro.setSelectedItem(Config.get("pantalla.filtro", "suave"));
        interna = new JComboBox<>(new String[]{"auto", "1920x1080", "1600x900", "1280x720", "960x540", "854x480", "640x360"}); interna.setEditable(true);
        interna.setSelectedItem(Config.get("pantalla.resolucion_interna", "auto"));
        vsync = new JCheckBox("Sincronizacion vertical (vsync)", Config.getBool("pantalla.vsync", true));
        fps = new JComboBox<>(new String[]{"0 (sin limite)", "30", "45", "60", "75", "90", "120", "144"});
        int fm = Config.getInt("pantalla.fps_max", 0); fps.setSelectedItem(fm == 0 ? "0 (sin limite)" : "" + fm);
        fps.setEditable(true);
        add(p, "Ventana - ancho:", anchoS); add(p, "Ventana - alto:", altoS); add(p, "", completa);
        add(p, "Escalado de la imagen:", modo); add(p, "Filtro:", filtro);
        add(p, "Resolucion interna del juego:", interna); add(p, "Limite de FPS:", fps); add(p, "", vsync);
        note(p, "ajustar = mantiene proporcion con barras negras | entero = solo multiplos enteros (pixeles nitidos) | estirar = llena la ventana.<br>"
            + "Resolucion interna: cuantos pixeles dibuja el juego. En PCs lentas bajala (960x540 o 640x360) para ganar FPS; 'auto' = tamano de la ventana.<br>"
            + "Limite de FPS: 0 usa el vsync del monitor. Bajarlo (30) ahorra bateria y calor.");
        filler(p); return p;
    }

    private static JComponent tabSonido() {
        row = 0; JPanel p = form();
        sonido = new JCheckBox("Sonido activado", Config.getBool("sonido.activo", true));
        volumen = new JSlider(0, 100, Math.max(0, Math.min(100, Config.getInt("sonido.volumen", 100)))); volumen.setPaintLabels(true); volumen.setMajorTickSpacing(25); volumen.setPaintTicks(true);
        add(p, "", sonido); add(p, "Volumen general:", volumen); filler(p); return p;
    }

    private static String captureName(KeyEvent e) {
        int vk = e.getKeyCode(), loc = e.getKeyLocation();
        if (vk >= KeyEvent.VK_A && vk <= KeyEvent.VK_Z || vk >= KeyEvent.VK_0 && vk <= KeyEvent.VK_9 && loc != KeyEvent.KEY_LOCATION_NUMPAD) return "" + (char) vk;
        if (vk >= KeyEvent.VK_NUMPAD0 && vk <= KeyEvent.VK_NUMPAD9) return "NUM" + (vk - KeyEvent.VK_NUMPAD0);
        if (vk >= KeyEvent.VK_F1 && vk <= KeyEvent.VK_F12) return "F" + (vk - KeyEvent.VK_F1 + 1);
        boolean r = loc == KeyEvent.KEY_LOCATION_RIGHT;
        switch (vk) {
            case KeyEvent.VK_SPACE: return "ESPACIO"; case KeyEvent.VK_COMMA: return "COMA"; case KeyEvent.VK_MINUS: return "MENOS";
            case KeyEvent.VK_PERIOD: return "PUNTO"; case KeyEvent.VK_SLASH: return "BARRA"; case KeyEvent.VK_SEMICOLON: return "PUNTOYCOMA";
            case KeyEvent.VK_EQUALS: return "IGUAL"; case KeyEvent.VK_OPEN_BRACKET: return "CORCHETE_IZQ"; case KeyEvent.VK_CLOSE_BRACKET: return "CORCHETE_DER";
            case KeyEvent.VK_BACK_SLASH: return "BARRA_INVERSA"; case KeyEvent.VK_ESCAPE: return "ESC"; case KeyEvent.VK_ENTER: return loc == KeyEvent.KEY_LOCATION_NUMPAD ? "NUM_ENTER" : "ENTER";
            case KeyEvent.VK_TAB: return "TAB"; case KeyEvent.VK_BACK_SPACE: return "RETROCESO"; case KeyEvent.VK_INSERT: return "INSERT"; case KeyEvent.VK_DELETE: return "SUPR";
            case KeyEvent.VK_RIGHT: return "DERECHA"; case KeyEvent.VK_LEFT: return "IZQUIERDA"; case KeyEvent.VK_DOWN: return "ABAJO"; case KeyEvent.VK_UP: return "ARRIBA";
            case KeyEvent.VK_PAGE_UP: return "REPAG"; case KeyEvent.VK_PAGE_DOWN: return "AVPAG"; case KeyEvent.VK_HOME: return "INICIO"; case KeyEvent.VK_END: return "FIN";
            case KeyEvent.VK_ADD: return "NUM_MAS"; case KeyEvent.VK_SUBTRACT: return "NUM_MENOS"; case KeyEvent.VK_MULTIPLY: return "NUM_POR"; case KeyEvent.VK_DIVIDE: return "NUM_DIV";
            case KeyEvent.VK_SHIFT: return r ? "SHIFT_DER" : "SHIFT_IZQ"; case KeyEvent.VK_CONTROL: return r ? "CTRL_DER" : "CTRL_IZQ"; case KeyEvent.VK_ALT: return r ? "ALT_DER" : "ALT_IZQ";
            default: return null;
        }
    }

    private static JComponent tabTeclado() {
        row = 0; JPanel p = form();
        note(p, "Hace clic en una tecla y apreta la nueva. Boton derecho del mouse o SUPR = dejar sin asignar. ESC siempre es 'Atras' y F1/F9/F10/F11 son del programa.");
        for (int i = 0; i < ACTS.length; i++) {
            JPanel pp = new JPanel(new GridLayout(1, 2, 8, 0));
            for (int c = 0; c < 2; c++) {
                final int ai = i, ci = c;
                JButton b = new JButton(); keyBtns[i][c] = b;
                b.addActionListener(e -> { b.setText("... apreta una tecla ..."); b.requestFocusInWindow(); });
                b.addMouseListener(new java.awt.event.MouseAdapter() { @Override public void mousePressed(java.awt.event.MouseEvent e) { if (SwingUtilities.isRightMouseButton(e)) { Controls.keys[ai][ci] = -1; refrescarControles(); } } });
                b.addKeyListener(new java.awt.event.KeyAdapter() {
                    @Override public void keyPressed(KeyEvent e) {
                        if (!b.getText().startsWith("...")) return;
                        e.consume();
                        if (e.getKeyCode() == KeyEvent.VK_DELETE) { Controls.keys[ai][ci] = -1; refrescarControles(); return; }
                        String n = captureName(e);
                        if (n == null || n.equals("TAB")) { refrescarControles(); return; }
                        int code = Controls.keyCodeOf(n);
                        if (code > 0 && !Controls.reservedKey(code)) Controls.keys[ai][ci] = code;
                        refrescarControles();
                    }
                });
                b.setFocusTraversalKeysEnabled(false);
                pp.add(b);
            }
            add(p, ACTS[i].label + ":", pp);
        }
        filler(p); refrescarControles(); return p;
    }

    private static JComponent tabJoystick() {
        row = 0; JPanel p = form();
        String[] names = Controls.padNameList(); String[] opts = new String[names.length + 1]; opts[0] = "-";
        System.arraycopy(names, 0, opts, 1, names.length);
        for (int i = 0; i < ACTS.length; i++) {
            JPanel pp = new JPanel(new GridLayout(1, 2, 8, 0));
            for (int c = 0; c < 2; c++) { JComboBox<String> cb = new JComboBox<>(opts); padCombos[i][c] = cb; pp.add(cb); }
            add(p, ACTS[i].label + " (2 botones):", pp);
        }
        palanca = new JCheckBox("Palanca izquierda funciona como cruceta", Controls.stickAsDpad);
        zona = new JSlider(10, 90, Math.round(Controls.deadzone * 100)); zona.setPaintTicks(true); zona.setMajorTickSpacing(20); zona.setPaintLabels(true);
        cursor = new JCheckBox("Cursor con la palanca derecha (para no usar el mouse)", Controls.cursorEnabled);
        velCursor = new JSlider(1, 10, Controls.cursorSpeed); velCursor.setPaintTicks(true); velCursor.setMajorTickSpacing(1); velCursor.setPaintLabels(true);
        iconos = new JComboBox<>(new String[]{"auto", "xbox", "ps", "switch"}); iconos.setSelectedItem(Config.get("joystick.iconos", "auto"));
        add(p, "", palanca); add(p, "Zona muerta (%):", zona); add(p, "", cursor); add(p, "Velocidad del cursor:", velCursor); add(p, "Iconos de botones:", iconos);
        estilo = new JComboBox<>(Pointer.styles().toArray(new String[0])); estilo.setSelectedItem(Config.get("puntero.estilo", "cruz")); add(p, "Estilo del puntero:", estilo);
        punteroVista = new JLabel(); punteroVista.setOpaque(true); punteroVista.setBackground(new java.awt.Color(40, 40, 46));
        estilo.addActionListener(e -> actualizarVistaPuntero());
        add(p, "Vista previa:", punteroVista); actualizarVistaPuntero();
        note(p, "A (boton de abajo) elige en los menus, B vuelve, START pausa, Y/triangulo activa la seleccion de botones en juego. SELECT+START abre los controles dentro del juego.");
        filler(p); refrescarControles(); return p;
    }

    private static JComponent tabJuego() {
        row = 0; JPanel p = form();
        premium = new JCheckBox("Premium desbloqueado (sin anuncios, todas las skins y opciones)", Config.getBool("juego.premium", true));
        videos = new JCheckBox("Videos con recompensa instantaneos (ruleta, lucky, monedas)", Config.getBool("juego.videos_gratis", true));
        monedas = new JSpinner(new SpinnerNumberModel(Config.getInt("juego.monedas_por_video", 10), 1, 999, 1));
        hasnet = new JCheckBox("Decirle al juego que hay internet (avanzado; normalmente apagado)", Config.getBool("juego.hasnet", false));
        idioma = new JComboBox<>(IDIOMA_TXT);
        { String cur = Config.get("idioma", "auto"); for (int i = 0; i < IDIOMA_VAL.length; i++) if (IDIOMA_VAL[i].equalsIgnoreCase(cur)) idioma.setSelectedIndex(i); }
        add(p, "Idioma del juego:", idioma);
        add(p, "", premium); add(p, "", videos); add(p, "Monedas por video:", monedas); add(p, "", hasnet);
        note(p, "Version personal sin Google Play ni anuncios. Si algo de esto causa problemas, destildalo y avisame.");
        filler(p); return p;
    }

    private static JComponent tabMods() {
        row = 0; JPanel p = form(); modBoxes.clear();
        File dir = new File(root, "mods"); dir.mkdirs();
        File[] subs = dir.listFiles(File::isDirectory);
        if (subs != null) { Arrays.sort(subs); for (File s : subs) {
            File pf = new File(s, "mod.properties"); if (!pf.exists()) continue;
            Properties pr = new Properties();
            try (Reader r = new InputStreamReader(new FileInputStream(pf), StandardCharsets.UTF_8)) { pr.load(r); } catch (IOException e) { continue; }
            String on = pr.getProperty("activo", "false").trim().toLowerCase();
            JCheckBox cb = new JCheckBox(s.getName() + (pr.getProperty("nombre") != null ? "  -  " + pr.getProperty("nombre") : ""), on.equals("true") || on.equals("si") || on.equals("1"));
            modBoxes.put(pf, cb); add(p, "", cb);
        } }
        if (modBoxes.isEmpty()) note(p, "Todavia no hay mods. Cada subcarpeta de la carpeta mods con un mod.properties es un mod.");
        JButton open = new JButton("Abrir carpeta mods");
        open.addActionListener(e -> { try { Desktop.getDesktop().open(dir); } catch (Exception ex) { JOptionPane.showMessageDialog(null, dir.getAbsolutePath()); } });
        add(p, "", open);
        note(p, "Un mod puede ocultar los controles tactiles (ocultar_controles=true) y reemplazar archivos del juego poniendolos en mods/&lt;nombre&gt;/assets/ con la misma ruta que los del APK.");
        filler(p); return p;
    }

    // ------------------------------------------------------------------ logica
    private static void refrescarControles() {
        for (int i = 0; i < ACTS.length; i++) {
            for (int c = 0; c < 2; c++) {
                if (keyBtns[i][c] != null) { int k = Controls.keys[i][c]; keyBtns[i][c].setText(k > 0 ? Controls.keyName(k) : "-"); }
                if (padCombos[i][c] != null) { int b = Controls.pad[i][c]; padCombos[i][c].setSelectedItem(b >= 0 ? Controls.padName(b) : "-"); }
            }
        }
        if (palanca != null) { palanca.setSelected(Controls.stickAsDpad); zona.setValue(Math.round(Controls.deadzone * 100)); cursor.setSelected(Controls.cursorEnabled); velCursor.setValue(Controls.cursorSpeed); }
    }

    private static boolean guardar() {
        try {
            Config.set("ventana.ancho", "" + anchoS.getValue()); Config.set("ventana.alto", "" + altoS.getValue());
            Config.set("ventana.pantalla_completa", "" + completa.isSelected());
            Config.set("pantalla.modo", "" + modo.getSelectedItem()); Config.set("pantalla.filtro", "" + filtro.getSelectedItem());
            String ri = ("" + interna.getSelectedItem()).trim().toLowerCase();
            if (!ri.equals("auto") && !ri.matches("\\d+x\\d+")) { JOptionPane.showMessageDialog(null, "Resolucion interna: usa 'auto' o algo como 960x540"); return false; }
            Config.set("pantalla.resolucion_interna", ri);
            Config.set("pantalla.vsync", "" + vsync.isSelected());
            int fm; try { fm = Integer.parseInt(("" + fps.getSelectedItem()).trim().split(" ")[0]); } catch (NumberFormatException e) { fm = -1; }
            if (fm < 0 || (fm > 0 && fm < 10)) { JOptionPane.showMessageDialog(null, "Limite de FPS: 0 o un numero desde 10"); return false; }
            Config.set("pantalla.fps_max", "" + fm);
            Config.set("sonido.activo", "" + sonido.isSelected()); Config.set("sonido.volumen", "" + volumen.getValue());
            Config.set("joystick.iconos", "" + iconos.getSelectedItem()); Config.set("puntero.estilo", "" + estilo.getSelectedItem());
            Config.set("idioma", IDIOMA_VAL[Math.max(0, idioma.getSelectedIndex())]);
            Config.set("juego.premium", "" + premium.isSelected()); Config.set("juego.videos_gratis", "" + videos.isSelected());
            Config.set("juego.monedas_por_video", "" + monedas.getValue()); Config.set("juego.hasnet", "" + hasnet.isSelected());
            Config.save();
            for (int i = 0; i < ACTS.length; i++) for (int c = 0; c < 2; c++) { String n = "" + padCombos[i][c].getSelectedItem(); Controls.pad[i][c] = n.equals("-") ? -1 : Controls.padCodeOf(n); }
            Controls.stickAsDpad = palanca.isSelected(); Controls.deadzone = zona.getValue() / 100f;
            Controls.cursorEnabled = cursor.isSelected(); Controls.cursorSpeed = velCursor.getValue();
            Controls.save();
            for (Map.Entry<File, JCheckBox> e : modBoxes.entrySet()) setModActivo(e.getKey(), e.getValue().isSelected());
            return true;
        } catch (Throwable t) { t.printStackTrace(); JOptionPane.showMessageDialog(null, "No se pudo guardar: " + t); return false; }
    }

    private static void setModActivo(File pf, boolean on) throws IOException {
        List<String> lines = new ArrayList<>(java.nio.file.Files.readAllLines(pf.toPath(), StandardCharsets.UTF_8));
        boolean found = false;
        for (int i = 0; i < lines.size(); i++) if (lines.get(i).trim().startsWith("activo")) { lines.set(i, "activo=" + on); found = true; }
        if (!found) lines.add("activo=" + on);
        java.nio.file.Files.write(pf.toPath(), lines, StandardCharsets.UTF_8);
    }

    private static void jugar() {
        try {
            File exe = new File(root, "LM.exe");
            if (exe.isFile()) new ProcessBuilder(exe.getPath()).directory(root).start();
            else JOptionPane.showMessageDialog(null, "Guardado. Abri el juego con LM.exe (o run.bat).");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, "No pude abrir LM.exe: " + e); }
    }

    /** Muestra el puntero elegido sobre fondo claro, oscuro y verde, y el listado de todos los disponibles. */
    static void actualizarVistaPuntero() {
        try {
            java.util.List<String> todos = Pointer.styles();
            int cell = 84, n = todos.size();
            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(Math.max(3, n) * cell, cell + 40, java.awt.image.BufferedImage.TYPE_INT_ARGB);
            java.awt.Graphics2D g = img.createGraphics();
            g.setColor(new java.awt.Color(40, 40, 46)); g.fillRect(0, 0, img.getWidth(), img.getHeight());
            java.awt.Color[] fondo = {new java.awt.Color(150, 200, 240), new java.awt.Color(60, 40, 25), new java.awt.Color(60, 120, 50)};
            String sel = "" + estilo.getSelectedItem();
            for (int i = 0; i < n; i++) {
                String nom = todos.get(i); Pointer p = Pointer.build(nom);
                int ox = i * cell;
                g.setColor(nom.equals(sel) ? new java.awt.Color(255, 220, 40) : new java.awt.Color(90, 90, 100)); g.fillRect(ox + 2, 2, cell - 4, cell - 4);
                g.setColor(fondo[0]); g.fillRect(ox + 4, 4, (cell - 8) / 3, cell - 8);
                g.setColor(fondo[1]); g.fillRect(ox + 4 + (cell - 8) / 3, 4, (cell - 8) / 3, cell - 8);
                g.setColor(fondo[2]); g.fillRect(ox + 4 + 2 * ((cell - 8) / 3), 4, (cell - 8) / 3, cell - 8);
                java.awt.image.BufferedImage bi = new java.awt.image.BufferedImage(p.w, p.h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
                bi.setRGB(0, 0, p.w, p.h, p.px, 0, p.w);
                int k = Math.max(1, Math.min((cell - 12) / p.w, (cell - 12) / p.h));
                int w = p.w * k, h = p.h * k;
                g.drawImage(bi, ox + (cell - w) / 2, (cell - h) / 2, w, h, null);
                g.setColor(java.awt.Color.WHITE); g.setFont(g.getFont().deriveFont(11f));
                g.drawString(nom.length() > 12 ? nom.substring(0, 12) : nom, ox + 4, cell + 16);
            }
            g.dispose();
            punteroVista.setIcon(new javax.swing.ImageIcon(img));
        } catch (Throwable t) { }
    }
}
