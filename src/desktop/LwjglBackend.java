package desktop;

import android.opengl.GLSurfaceView;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.nio.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryUtil;

import static org.lwjgl.glfw.GLFW.*;

/**
 * Ventana GLFW + contexto OpenGL + hilo de render + entrada.
 * El juego dibuja en un framebuffer de tamano fijo (su "pantalla virtual") y despues se escala a la ventana
 * (ajustar / entero / estirar), asi la ventana se puede redimensionar o pasar a pantalla completa (F11).
 * F1 (o F10) = configurar controles, F9 = ocultar/mostrar los controles tactiles.
 */
public class LwjglBackend implements GLBackend {
    private long win;
    private volatile GLSurfaceView view;
    private double sx = 1, sy = 1;      // ventana -> framebuffer
    private boolean down;
    private long frame;
    private boolean ovErr;
    private int winW, winH;             // tamano real del framebuffer de la ventana
    private boolean useFbo, vsync = true, linear = true;
    private int fbo, fboTex, fboDepth;
    private String mode = "ajustar";
    private int rx, ry, rw, rh;         // rectangulo donde se ve el juego dentro de la ventana (origen arriba-izquierda)
    private boolean fullscreen, pendingFullscreen;
    private final int[] savedPos = new int[2], savedSize = new int[2];

    private static final class Img { int tex; ByteBuffer buf; boolean nearest; }
    private final Img ovImg = new Img(), menuImg = new Img(), curImg = new Img();

    // cursor virtual (palanca derecha): posicion en pixeles del framebuffer, origen arriba-izquierda
    private double curX = -1, curY = -1;
    private boolean cursorShown, padDown;
    private long lastCurNs;
    // navegacion de menus con joystick (Nav) y botones/glifos
    private static final Object CHIP = new Object();
    private String family = "xbox", lastPadName = "";
    private final java.util.Map<String, Img> glyphs = new java.util.HashMap<>();
    private boolean clickPending; private long clickUpAt; private float clickVX, clickVY;
    private Class<?> ccClass; private java.lang.reflect.Field fRenderer, fIngame; private boolean lastMenuMode;
    private static final int CUR = 28;
    private static int[] curPixels;

    private final GL11Impl gl = new GL11Impl();
    private final boolean[] padBtn = new boolean[15];
    private final float[] padAx = new float[6];
    private final Controls.Sink sink = this::key;

    // ------------------------------------------------------------------ dibujo 2D auxiliar
    private void upload(Img im, int[] px, int w, int h) {
        if (im.tex == 0) im.tex = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, im.tex);
        if (im.buf == null || im.buf.capacity() < w * h * 4) { if (im.buf != null) MemoryUtil.memFree(im.buf); im.buf = MemoryUtil.memAlloc(w * h * 4); }
        im.buf.clear();
        im.buf.asIntBuffer().put(px, 0, w * h);   // ARGB little-endian = bytes B,G,R,A -> GL_BGRA
        im.buf.limit(w * h * 4);
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, im.nearest ? GL11.GL_NEAREST : GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, im.nearest ? GL11.GL_NEAREST : GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0, GL12.GL_BGRA, GL11.GL_UNSIGNED_BYTE, im.buf);
    }

    /** Guarda el estado GL del juego, prepara un estado simple para dibujar un quad 2D, ejecuta body y restaura todo. */
    private void with2D(boolean blend, Runnable body) {
        int prog = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        int arr = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
        int el = GL11.glGetInteger(GL15.GL_ELEMENT_ARRAY_BUFFER_BINDING);
        int at = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        int fb = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);
        GL11.glPushClientAttrib(GL11.GL_CLIENT_ALL_ATTRIB_BITS);
        try {
            GL20.glUseProgram(0);
            GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
            GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, 0);
            GL13.glActiveTexture(GL13.GL_TEXTURE0);
            GL11.glEnable(GL11.GL_TEXTURE_2D);
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            GL11.glDisable(GL11.GL_CULL_FACE);
            GL11.glDisable(GL11.GL_LIGHTING);
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
            if (blend) { GL11.glEnable(GL11.GL_BLEND); GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA); }
            else GL11.glDisable(GL11.GL_BLEND);
            GL11.glColor4f(1, 1, 1, 1);
            body.run();
        } finally {
            GL11.glPopClientAttrib();
            GL11.glPopAttrib();
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fb);
            GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, arr);
            GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, el);
            GL13.glActiveTexture(at);
            GL20.glUseProgram(prog);
        }
    }

    /** Dibuja la textura tex ocupando el rectangulo (vx,vy,vw,vh) de la ventana (origen abajo-izquierda). imageTopFirst: la imagen viene con la fila de arriba primero. */
    private void quad(int tex, int vx, int vy, int vw, int vh, boolean imageTopFirst) {
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, tex);
        GL11.glViewport(vx, vy, vw, vh);
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPushMatrix(); GL11.glLoadIdentity();
        GL11.glOrtho(0, 1, 0, 1, -1, 1);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glPushMatrix(); GL11.glLoadIdentity();
        float vb = imageTopFirst ? 1f : 0f, vt = imageTopFirst ? 0f : 1f;
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2f(0, vb); GL11.glVertex2f(0, 0);
        GL11.glTexCoord2f(1, vb); GL11.glVertex2f(1, 0);
        GL11.glTexCoord2f(1, vt); GL11.glVertex2f(1, 1);
        GL11.glTexCoord2f(0, vt); GL11.glVertex2f(0, 1);
        GL11.glEnd();
        GL11.glMatrixMode(GL11.GL_PROJECTION); GL11.glPopMatrix();
        GL11.glMatrixMode(GL11.GL_MODELVIEW); GL11.glPopMatrix();
    }

    /** Superpone las vistas de Android (splash, etc.) dibujadas por Java2D, sobre la pantalla virtual del juego. */
    private void drawOverlay() {
        Overlay.tick();
        if (!Overlay.active) return;
        final android.graphics.Bitmap b = Overlay.bmp;
        if (b == null) return;
        with2D(true, () -> {
            if (Overlay.fresh) {
                Overlay.fresh = false;
                upload(ovImg, ((java.awt.image.DataBufferInt) b.img.getRaster().getDataBuffer()).getData(), b.getWidth(), b.getHeight());
            }
            quad(ovImg.tex, 0, 0, Env.width, Env.height, true);
        });
    }

    /** Pasa la pantalla virtual (FBO) a la ventana, segun el modo elegido. */
    private void present() {
        if (winW <= 0 || winH <= 0) return;
        computeRect();
        with2D(false, () -> {
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
            GL11.glViewport(0, 0, winW, winH);
            GL11.glClearColor(0f, 0f, 0f, 1f);
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, fboTex);
            int f = linear ? GL11.GL_LINEAR : GL11.GL_NEAREST;
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, f);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, f);
            quad(fboTex, rx, winH - ry - rh, rw, rh, false);
        });
    }

    private void computeRect() {
        double W = Env.width, H = Env.height;
        if (mode.equals("estirar")) { rx = 0; ry = 0; rw = winW; rh = winH; return; }
        double s = Math.min(winW / W, winH / H);
        if (mode.equals("entero") && s >= 1) s = Math.floor(s);
        rw = Math.max(1, (int) Math.round(W * s)); rh = Math.max(1, (int) Math.round(H * s));
        rx = (winW - rw) / 2; ry = (winH - rh) / 2;
    }

    /** Menu de controles (F1): imagen Java2D centrada en la ventana. */
    private void drawMenu() {
        if (!ControlsMenu.isOpen() || winW <= 0 || winH <= 0) return;
        final boolean fresh = ControlsMenu.render();
        int[] r = menuRect();
        with2D(true, () -> {
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, menuImg.tex);
            if (fresh || menuImg.tex == 0) upload(menuImg, ControlsMenu.pixels, ControlsMenu.W, ControlsMenu.H);
            quad(menuImg.tex, r[0], winH - r[1] - r[3], r[2], r[3], true);
        });
    }

    private int[] menuRect() {
        double s = Math.min(winW / (double) ControlsMenu.W, winH / (double) ControlsMenu.H);
        int w = Math.max(1, (int) Math.round(ControlsMenu.W * s)), h = Math.max(1, (int) Math.round(ControlsMenu.H * s));
        return new int[]{(winW - w) / 2, (winH - h) / 2, w, h};
    }

    // ------------------------------------------------------------------ pantalla virtual (FBO)
    private boolean createFbo(int w, int h) {
        try {
            if (!GL.getCapabilities().OpenGL30) return false;
            fboTex = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, fboTex);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, 0L);
            fboDepth = GL30.glGenRenderbuffers();
            GL30.glBindRenderbuffer(GL30.GL_RENDERBUFFER, fboDepth);
            GL30.glRenderbufferStorage(GL30.GL_RENDERBUFFER, GL30.GL_DEPTH24_STENCIL8, w, h);
            fbo = GL30.glGenFramebuffers();
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
            GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, fboTex, 0);
            GL30.glFramebufferRenderbuffer(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_STENCIL_ATTACHMENT, GL30.GL_RENDERBUFFER, fboDepth);
            boolean ok = GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER) == GL30.GL_FRAMEBUFFER_COMPLETE;
            if (!ok) GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
            else GLX.screenFbo = fbo;
            return ok;
        } catch (Throwable t) {
            t.printStackTrace();
            try { GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0); } catch (Throwable t2) { }
            return false;
        }
    }

    @Override public void start(GLSurfaceView v) {
        view = v;
        Thread t = new Thread(this::run, "GLThread");
        t.start();
    }

    private void run() {
        try { run0(); }
        catch (Throwable t) {
            t.printStackTrace();
            try { glfwDestroyWindow(win); glfwTerminate(); } catch (Throwable t2) { }
            Exit.arm();
            try { android.app.Activity a = Env.activity; if (a != null) a.finish(); else System.exit(0); } catch (Throwable t3) { System.exit(0); }
        }
    }

    private void run0() {
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) throw new IllegalStateException("No se pudo iniciar GLFW");
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_DEPTH_BITS, 24);
        glfwWindowHint(GLFW_STENCIL_BITS, 8);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        win = glfwCreateWindow(Env.width, Env.height, "Lost Miner", 0, 0);
        if (win == 0) throw new IllegalStateException("No se pudo crear la ventana");
        glfwMakeContextCurrent(win);
        vsync = Config.getBool("pantalla.vsync", true);
        glfwSwapInterval(vsync ? 1 : 0);
        GL.createCapabilities();
        System.out.println("[gl] " + GL11.glGetString(GL11.GL_VERSION) + " / " + GL11.glGetString(GL11.GL_RENDERER));
        int fm = Config.getInt("pantalla.fps_max", 0);
        fpsNs = fm >= 10 ? 1_000_000_000L / fm : 0;
        nextFrameNs = System.nanoTime();
        mode = Config.get("pantalla.modo", "ajustar").toLowerCase();
        linear = !Config.get("pantalla.filtro", "suave").toLowerCase().startsWith("nit");
        updateSize();
        // tamano de la pantalla virtual del juego: el de la ventana al abrir, o el elegido en ajustes.txt
        int vw = winW > 0 ? winW : Env.width, vh = winH > 0 ? winH : Env.height;
        String ri = Config.get("pantalla.resolucion_interna", "auto").toLowerCase();
        if (ri.matches("\\d+x\\d+")) { String[] p = ri.split("x"); vw = Math.max(320, Integer.parseInt(p[0])); vh = Math.max(240, Integer.parseInt(p[1])); }
        useFbo = createFbo(vw, vh);
        if (useFbo) { Env.width = vw; Env.height = vh; }
        else { System.out.println("[gl] sin framebuffer intermedio: la pantalla virtual sigue el tamano de la ventana"); updateSize(); }
        System.out.println("[gl] pantalla virtual " + Env.width + "x" + Env.height + " (modo " + mode + ", fbo=" + useFbo + ")");
        setupInput();
        if (Config.getBool("ventana.pantalla_completa", false)) pendingFullscreen = true;
        GLSurfaceView.Renderer r = view.renderer;
        r.onSurfaceCreated(gl, null);
        r.onSurfaceChanged(gl, Env.width, Env.height);
        int lw = Env.width, lh = Env.height;
        while (!glfwWindowShouldClose(win)) {
            if (useFbo) { GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo); GL11.glViewport(0, 0, Env.width, Env.height); }
            Runnable e;
            while ((e = view.events.poll()) != null) { try { e.run(); } catch (Throwable t) { t.printStackTrace(); } }
            if (Env.width != lw || Env.height != lh) { lw = Env.width; lh = Env.height; r.onSurfaceChanged(gl, lw, lh); }
            if (!view.paused) {
                updateMode();
                noBloqueo();
                Nav.beginFrame();
                try { r.onDrawFrame(gl); } catch (Throwable t) { t.printStackTrace(); }
                try { if (guides() && Nav.menuMode && !ControlsMenu.isOpen()) { float[] c = chipRect(); Nav.addExtra(CHIP, c[0], c[1], c[2], c[3]); } Nav.endFrame(); } catch (Throwable t) { t.printStackTrace(); }
                try { drawOverlay(); } catch (Throwable t) { if (!ovErr) { ovErr = true; t.printStackTrace(); } }
                frame++;
                if (frame == 1 || frame == 30 || frame == 300 || frame % 3000 == 0) {
                    int err = GL11.glGetError();
                    System.out.println("[gl] frame " + frame + " glError=0x" + Integer.toHexString(err));
                }
            }
            if (useFbo) { try { present(); } catch (Throwable t) { t.printStackTrace(); } }
            // present() deja enlazada la pantalla virtual: los dibujos de encima (menu F1, resaltado de botones, puntero) tienen que ir a la VENTANA
            if (useFbo) { try { GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0); GL11.glViewport(0, 0, winW, winH); } catch (Throwable t) { } }
            try { drawMenu(); } catch (Throwable t) { if (!menuErr) { menuErr = true; System.out.println("[menu] ERROR al dibujar el menu:"); t.printStackTrace(); } }
            try { drawNavUi(); } catch (Throwable t) { if (!navErr) { navErr = true; System.out.println("[nav] error al dibujar:"); t.printStackTrace(); } }
            try { drawCursor(); } catch (Throwable t) { if (!ovErr) { ovErr = true; t.printStackTrace(); } }
            glfwSwapBuffers(win);
            if (frame == 3) { Splash.close(); try { glfwFocusWindow(win); } catch (Throwable t) { } }
            if (frame == 20) { try { glfwFocusWindow(win); } catch (Throwable t) { } }
            if (fpsNs > 0) {                                  // limitador de FPS (pantalla.fps_max)
                long t = nextFrameNs, n = System.nanoTime();
                if (t > n) { try { long w = t - n; if (w > 2_000_000) Thread.sleep((w - 1_000_000) / 1_000_000); while (System.nanoTime() < t) Thread.onSpinWait(); } catch (InterruptedException ie) { } }
                nextFrameNs = Math.max(t, n - fpsNs) + fpsNs;
            }
            glfwPollEvents();
            pollGamepad();
            Nav.tick();
            if (clickPending && System.currentTimeMillis() >= clickUpAt) { clickPending = false; touchV(MotionEvent.ACTION_UP, clickVX, clickVY); }
            if (pendingFullscreen) { pendingFullscreen = false; toggleFullscreen(); }
        }
        Exit.arm();
        Env.runOnUi(() -> { try { android.app.Activity a = Env.activity; if (a != null) a.finish(); else System.exit(0); } catch (Throwable t) { System.exit(0); } });
    }

    private void toggleFullscreen() {
        try {
            if (!fullscreen) {
                int[] x = new int[1], y = new int[1], w = new int[1], h = new int[1];
                glfwGetWindowPos(win, x, y); glfwGetWindowSize(win, w, h);
                savedPos[0] = x[0]; savedPos[1] = y[0]; savedSize[0] = w[0]; savedSize[1] = h[0];
                long mon = glfwGetPrimaryMonitor();
                GLFWVidMode vm = mon == 0 ? null : glfwGetVideoMode(mon);
                if (vm == null) return;
                glfwSetWindowMonitor(win, mon, 0, 0, vm.width(), vm.height(), vm.refreshRate());
                fullscreen = true;
            } else {
                glfwSetWindowMonitor(win, 0, savedPos[0], savedPos[1], Math.max(320, savedSize[0]), Math.max(240, savedSize[1]), GLFW_DONT_CARE);
                fullscreen = false;
            }
            glfwSwapInterval(vsync ? 1 : 0);
            updateSize();
        } catch (Throwable t) { t.printStackTrace(); }
    }

    private void updateSize() {
        int[] fw = new int[1], fh = new int[1], ww = new int[1], wh = new int[1];
        glfwGetFramebufferSize(win, fw, fh);
        glfwGetWindowSize(win, ww, wh);
        winW = fw[0]; winH = fh[0];
        if (!useFbo && fw[0] > 0 && fh[0] > 0) { Env.width = fw[0]; Env.height = fh[0]; }
        sx = ww[0] > 0 ? (double) fw[0] / ww[0] : 1;
        sy = wh[0] > 0 ? (double) fh[0] / wh[0] : 1;
    }

    // ------------------------------------------------------------------ entrada
    /** Posicion del mouse en la ventana (px del framebuffer) -> coordenadas de la pantalla virtual del juego. */
    private void touch(int action, double x, double y) {
        double px = x * sx, py = y * sy, vx = px, vy = py;
        if (useFbo && rw > 0 && rh > 0) {
            vx = (px - rx) * Env.width / rw;
            vy = (py - ry) * Env.height / rh;
            vx = Math.max(0, Math.min(Env.width - 1, vx));
            vy = Math.max(0, Math.min(Env.height - 1, vy));
        }
        final MotionEvent ev = MotionEvent.obtain(action, (float) vx, (float) vy);
        final GLSurfaceView v = view;
        Env.runOnUi(() -> v.onTouchEvent(ev));
    }


    // ------------------------------------------------------------------ navegacion de menus (Nav)
    /** Pantalla virtual -> ventana (px, origen arriba-izquierda). */
    private double[] vToWin(double x, double y) {
        if (useFbo && rw > 0 && rh > 0) return new double[]{rx + x * rw / Env.width, ry + y * rh / Env.height};
        return new double[]{x * winW / Math.max(1, Env.width), y * winH / Math.max(1, Env.height)};
    }

    private void touchV(int action, float vx, float vy) {
        final MotionEvent ev = MotionEvent.obtain(action, vx, vy);
        final GLSurfaceView v = view;
        Env.runOnUi(() -> v.onTouchEvent(ev));
    }

    /** true si el juego esta en sus menus (fuera de un mundo). */
    private java.lang.reflect.Field fBloqueo; private boolean bloqueoErr;
    /** Anula el cartel "unregistered version": mantiene en false el bloqueo del juego. */
    private void noBloqueo() {
        if (bloqueoErr) return;
        try {
            if (fBloqueo == null) fBloqueo = Class.forName("com.fsilva.marcelo.lostminer.game.MRenderer", false, Env.gameLoader).getField("bloqueiaAfterAWhile");
            fBloqueo.setBoolean(null, false);
        } catch (Throwable t) { bloqueoErr = true; System.out.println("[aviso] no se pudo anular el bloqueo: " + t); }
    }

    private void updateMode() {
        boolean mm = false;
        try {
            if (Env.gameLoader != null) {
                if (ccClass == null) ccClass = Class.forName("com.fsilva.marcelo.lostminer.utils.ClassContainer", false, Env.gameLoader);
                if (fRenderer == null) fRenderer = ccClass.getField("renderer");
                Object r = fRenderer.get(null);
                if (r != null) {
                    if (fIngame == null) fIngame = r.getClass().getField("ingame");
                    mm = !fIngame.getBoolean(r);
                }
            }
        } catch (Throwable t) { mm = false; }
        Nav.menuMode = mm;
        if (mm != lastMenuMode) {
            lastMenuMode = mm;
            System.out.println("[nav] " + (mm ? "menus: la cruceta/A elige botones" : "en juego (Y = elegir botones)"));
            if (!mm) { Nav.manual = false; Nav.show = false; }
            Nav.forgetFocus();
        }
    }

    /** Guias en pantalla (recuadro "CONTROLES"): apagadas por defecto; pantalla.mostrar_guias=true las vuelve a mostrar. */
    private static boolean guides() { return Config.getBool("pantalla.mostrar_guias", false); }

    private float[] chipRect() {
        float sc = Math.max(0.6f, Math.min(1.6f, Env.height / 720f));
        float x0 = 12 * sc, y1 = Env.height - 12 * sc;
        return new float[]{x0, y1 - 44 * sc, x0 + 250 * sc, y1};
    }

    private Img glyph(String name) {
        String key = family + "/" + name;
        if (glyphs.containsKey(key)) return glyphs.get(key);
        Img im = null;
        try {
            java.io.File f = new java.io.File(Main.core("glifos"), family + "/" + name + ".png");
            if (f.isFile()) {
                java.awt.image.BufferedImage bi = javax.imageio.ImageIO.read(f);
                int w = bi.getWidth(), h = bi.getHeight();
                int[] px = bi.getRGB(0, 0, w, h, null, 0, w);
                im = new Img(); upload(im, px, w, h);
            }
        } catch (Throwable t) { System.out.println("[nav] glifo " + key + ": " + t); }
        glyphs.put(key, im);
        return im;
    }

    private static Img chipTex;
    private void drawChip() {
        float[] c = chipRect();
        double[] a = vToWin(c[0], c[1]), b = vToWin(c[2], c[3]);
        if (chipTex == null) {
            java.awt.image.BufferedImage bi = new java.awt.image.BufferedImage(250, 44, java.awt.image.BufferedImage.TYPE_INT_ARGB);
            java.awt.Graphics2D g = bi.createGraphics();
            g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setColor(new java.awt.Color(20, 20, 24, 215)); g.fillRoundRect(0, 0, 250, 44, 14, 14);
            g.setColor(new java.awt.Color(255, 210, 70)); g.setStroke(new java.awt.BasicStroke(2f)); g.drawRoundRect(1, 1, 247, 41, 14, 14);
            g.setFont(new java.awt.Font(java.awt.Font.SANS_SERIF, java.awt.Font.BOLD, 17));
            g.setColor(java.awt.Color.WHITE); g.drawString("CONTROLES  (F1 / SELECT)", 14, 28);
            g.dispose();
            chipTex = new Img(); upload(chipTex, ((java.awt.image.DataBufferInt) bi.getRaster().getDataBuffer()).getData(), 250, 44);
        }
        final int px = (int) a[0], py = (int) a[1], pw = (int) (b[0] - a[0]), ph = (int) (b[1] - a[1]);
        with2D(true, () -> quad(chipTex.tex, px, winH - py - ph, pw, ph, true));
    }

    private void drawNavUi() {
        if (winW <= 0 || ControlsMenu.isOpen()) return;
        if (Nav.menuMode && guides()) drawChip();
        final Nav.Entry f = Nav.focus();
        if (Nav.active()) {
            int cnt = Nav.entries().size();
            if (cnt != lastNavCount) { lastNavCount = cnt; System.out.println("[nav] botones detectados: " + cnt); }
        }
        if (Nav.active() && Config.getBool("joystick.depurar_botones", false)) {       // para ver que botones detecta
            for (final Nav.Entry e : Nav.entries()) {
                double[] a0 = vToWin(e.x0, e.y0), b0 = vToWin(e.x1, e.y1);
                final float ax = (float) a0[0], ay = winH - (float) b0[1], bx = (float) b0[0], by = winH - (float) a0[1];
                with2D(true, () -> {
                    GL11.glDisable(GL11.GL_TEXTURE_2D); GL11.glViewport(0, 0, winW, winH);
                    GL11.glMatrixMode(GL11.GL_PROJECTION); GL11.glPushMatrix(); GL11.glLoadIdentity(); GL11.glOrtho(0, winW, 0, winH, -1, 1);
                    GL11.glMatrixMode(GL11.GL_MODELVIEW); GL11.glPushMatrix(); GL11.glLoadIdentity();
                    GL11.glLineWidth(1f); GL11.glColor4f(0.3f, 0.8f, 1f, 0.9f);
                    GL11.glBegin(GL11.GL_LINE_LOOP); GL11.glVertex2f(ax, ay); GL11.glVertex2f(bx, ay); GL11.glVertex2f(bx, by); GL11.glVertex2f(ax, by); GL11.glEnd();
                    GL11.glMatrixMode(GL11.GL_PROJECTION); GL11.glPopMatrix(); GL11.glMatrixMode(GL11.GL_MODELVIEW); GL11.glPopMatrix();
                });
            }
        }
        if (!Nav.active() || !Nav.show || f == null) return;
        double[] a = vToWin(f.x0, f.y0), b = vToWin(f.x1, f.y1);
        final float x0 = (float) a[0], y0 = winH - (float) b[1], x1 = (float) b[0], y1 = winH - (float) a[1];
        final float pulse = 0.5f + 0.5f * (float) Math.sin(System.nanoTime() / 2.2e8);
        final boolean pressed = clickPending;
        with2D(true, () -> {
            GL11.glDisable(GL11.GL_TEXTURE_2D);
            GL11.glViewport(0, 0, winW, winH);
            GL11.glMatrixMode(GL11.GL_PROJECTION); GL11.glPushMatrix(); GL11.glLoadIdentity();
            GL11.glOrtho(0, winW, 0, winH, -1, 1);
            GL11.glMatrixMode(GL11.GL_MODELVIEW); GL11.glPushMatrix(); GL11.glLoadIdentity();
            GL11.glColor4f(1f, 0.82f, 0.27f, pressed ? 0.45f : 0.12f + 0.12f * pulse);
            GL11.glBegin(GL11.GL_QUADS); GL11.glVertex2f(x0, y0); GL11.glVertex2f(x1, y0); GL11.glVertex2f(x1, y1); GL11.glVertex2f(x0, y1); GL11.glEnd();
            float lw = Math.max(3f, winH / 220f);
            GL11.glLineWidth(lw + 2f); GL11.glColor4f(0f, 0f, 0f, 0.85f);
            GL11.glBegin(GL11.GL_LINE_LOOP); GL11.glVertex2f(x0, y0); GL11.glVertex2f(x1, y0); GL11.glVertex2f(x1, y1); GL11.glVertex2f(x0, y1); GL11.glEnd();
            GL11.glLineWidth(lw); GL11.glColor4f(1f, 0.85f + 0.15f * pulse, 0.3f, 1f);
            GL11.glBegin(GL11.GL_LINE_LOOP); GL11.glVertex2f(x0, y0); GL11.glVertex2f(x1, y0); GL11.glVertex2f(x1, y1); GL11.glVertex2f(x0, y1); GL11.glEnd();
            GL11.glMatrixMode(GL11.GL_PROJECTION); GL11.glPopMatrix();
            GL11.glMatrixMode(GL11.GL_MODELVIEW); GL11.glPopMatrix();
            GL11.glEnable(GL11.GL_TEXTURE_2D);
        });
        // glifo del boton que "aprieta": el de abajo (A / X / B de Switch) en la esquina del recuadro
        final Img g = glyph("abajo");
        if (g != null && g.tex != 0) {
            final int sz = Math.max(28, Math.min(56, winH / 14));
            final int gx = (int) x1 - sz / 2, gy = (int) y0 - sz / 2;
            with2D(true, () -> quad(g.tex, gx, gy, sz, sz, true));
        }
    }

    /** Click del cursor virtual (boton CLICK del joystick/teclado): toca la pantalla donde esta el cursor. */
    private void cursorClick(boolean downNow) {
        if (ControlsMenu.isOpen() || curX < 0) return;
        if (downNow && !padDown) { padDown = true; cursorShown = true; touch(MotionEvent.ACTION_DOWN, curX / sx, curY / sy); }
        else if (!downNow && padDown) { padDown = false; touch(MotionEvent.ACTION_UP, curX / sx, curY / sy); }
    }

    /** Mueve el cursor con la palanca derecha (llamar una vez por cuadro). */
    private void updateCursor() {
        long now = System.nanoTime();
        double dt = lastCurNs == 0 ? 0 : Math.min(0.1, (now - lastCurNs) / 1e9);
        lastCurNs = now;
        if (curX < 0 && winW > 0) { curX = winW / 2.0; curY = winH / 2.0; }
        if (!Controls.cursorEnabled || ControlsMenu.isOpen()) return;
        float vx = Controls.curVx, vy = Controls.curVy;
        if (vx == 0 && vy == 0) return;
        double speed = 120.0 * Controls.cursorSpeed * Math.max(1, Math.min(winW, winH) / 720.0);   // px/s al fondo
        curX = Math.max(0, Math.min(winW - 1, curX + vx * speed * dt));
        curY = Math.max(0, Math.min(winH - 1, curY + vy * speed * dt));
        cursorShown = true; Nav.show = false;
        if (padDown) touch(MotionEvent.ACTION_MOVE, curX / sx, curY / sy);
    }

    private int curW = 7, curH = 7; private boolean curArrow, curCustom; private boolean curLogged;

    private void buildCursor() {
        Pointer p = Pointer.build(Config.get("puntero.estilo", "cruz"));
        curPixels = p.px; curW = p.w; curH = p.h; curArrow = p.arrow; curCustom = p.custom;
    }

    /** puntero.siempre=true: el puntero se ve siempre (aunque no se detecte ningun mando). */
    private static boolean siempre() { return Config.getBool("puntero.siempre", true); }

    private void drawCursor() {
        if (siempre() && !cursorForced) { cursorForced = true; cursorShown = true; if (curX < 0 && winW > 0) { curX = winW / 2.0; curY = winH / 2.0; } }
        if (!cursorShown || !Controls.cursorEnabled || ControlsMenu.isOpen() || winW <= 0) return;
        if (curPixels == null) buildCursor();
        final int px = (int) curX, py = (int) curY;
        with2D(true, () -> {
            if (curImg.tex == 0) { curImg.nearest = true; upload(curImg, curPixels, curW, curH); }
            int k = Math.max(2, Math.round(Math.min(winW, winH) / 400f));      // ~ tamano del puntero del mouse
            if (!curArrow) k = Math.max(3, Math.round(Math.min(winW, winH) / 170f));
            if (curCustom) { k = 1; int big = Math.max(curW, curH); int want = Math.max(24, Math.round(Math.min(winW, winH) / 24f)); k = Math.max(1, Math.round((float) want / big)); }
            int w = curW * k, h = curH * k;
            if (!curLogged) { curLogged = true; System.out.println("[puntero] dibujando (" + (curArrow ? "flecha" : "cruz") + ", " + w + "x" + h + " px)"); }
            if (curArrow) quad(curImg.tex, px, winH - py - h, w, h, true);              // la punta de la flecha es el punto de clic
            else quad(curImg.tex, px - w / 2, winH - py - h / 2, w, h, true);         // la cruz tiene el centro como punto de clic
        });
    }

    /** Y: abre el inventario/crafteo tocando el boton de los tres puntos (arriba a la derecha) del juego. */
    private void openCrafting() {
        try {
            if (ccClass == null) ccClass = Class.forName("com.fsilva.marcelo.lostminer.utils.ClassContainer", false, Env.gameLoader);
            if (fRenderer == null) fRenderer = ccClass.getField("renderer");
            Object r = fRenderer.get(null);
            Object g = r.getClass().getField("gui1").get(r);
            Class<?> gc = g.getClass();
            int xi = gc.getField("XIniNew").getInt(g), bx = gc.getField("boxX_ini").getInt(g), y3 = gc.getField("Yfinal_botao3pontos").getInt(g);
            Class<?> cfg = Class.forName("com.fsilva.marcelo.lostminer.globalvalues.GameConfigs", false, Env.gameLoader);
            int bm = cfg.getField("bordaMaxX").getInt(null);
            float vx = (xi + bx) / 2f - bm, vy = Math.max(4, y3 / 2f);
            if (!clickPending) { touchV(MotionEvent.ACTION_DOWN, vx, vy); clickVX = vx; clickVY = vy; clickPending = true; clickUpAt = System.currentTimeMillis() + 110; }
        } catch (Throwable t) { System.out.println("[nav] no se pudo abrir el crafteo con Y: " + t); Nav.toggleManual(); }
    }

    private void key(int action, int code, int source) {
        if (code == -2) return;                      // MENU: lo maneja Nav (ver installNavHook)
        if (code < 0) { cursorClick(action == KeyEvent.ACTION_DOWN); return; }
        final KeyEvent ev = new KeyEvent(action, code, source);
        final GLSurfaceView v = view;
        Env.runOnUi(() -> { if (action == KeyEvent.ACTION_DOWN) v.onKeyDown(code, ev); else v.onKeyUp(code, ev); });
    }

    private void toggleChipOrTap(Nav.Entry e) {
        if (e != null && e.w == CHIP) { toggleMenu("recuadro"); return; }
        float vx = e != null ? e.cx() : Env.width / 2f, vy = e != null ? e.cy() : Env.height / 2f;
        touchV(MotionEvent.ACTION_DOWN, vx, vy);
        clickVX = vx; clickVY = vy; clickPending = true; clickUpAt = System.currentTimeMillis() + 110;
    }

    private void installNavHook() {
        Controls.nav = (a, down, s) -> {
            if (a == Controls.Act.ATRAS) { if (down && !Nav.menuMode && !ControlsMenu.isOpen()) Nav.toggleManual(); return false; }
            if (a == Controls.Act.MENU) { if (down && !Nav.menuMode && !ControlsMenu.isOpen()) openCrafting(); return true; }
            if (!Nav.active() || ControlsMenu.isOpen()) return false;
            switch (a) {
                case IZQUIERDA: if (down) cursorShown = false; Nav.dirEvent(0, down); return true;
                case DERECHA: if (down) cursorShown = false; Nav.dirEvent(1, down); return true;
                case ARRIBA: if (down) cursorShown = false; Nav.dirEvent(2, down); return true;
                case ABAJO: if (down) cursorShown = false; Nav.dirEvent(3, down); return true;
                case A:
                    if (!down && aViaCursor) { aViaCursor = false; cursorClick(false); return true; }
                    if (down && cursorShown && Controls.cursorEnabled) { aViaCursor = true; cursorClick(true); return true; }   // con el puntero visible, A hace clic donde esta el puntero
                    if (down) { Nav.show = true; if (!clickPending) toggleChipOrTap(Nav.clickTarget()); } return true;
                case B: s.key(down ? Controls.ACTION_DOWN : Controls.ACTION_UP, 4, 0x401); return true;   // atras
                default: return false;
            }
        };
    }

    private void setupInput() {
        installNavHook();
        glfwSetFramebufferSizeCallback(win, (w, fw, fh) -> updateSize());
        glfwSetWindowSizeCallback(win, (w, ww, wh) -> updateSize());
        glfwSetMouseButtonCallback(win, (w, button, action, mods) -> {
            // clic derecho o del medio = abrir/cerrar el menu de controles (por si las teclas F no llegan, ej. notebooks con Fn)
            if ((button == GLFW_MOUSE_BUTTON_RIGHT || button == GLFW_MOUSE_BUTTON_MIDDLE) && action == GLFW_PRESS) { toggleMenu("mouse"); return; }
            if (button != GLFW_MOUSE_BUTTON_LEFT) return;
            double[] x = new double[1], y = new double[1];
            glfwGetCursorPos(w, x, y);
            if (mouseLogs++ < 12) System.out.println("[mouse] boton izq " + (action == GLFW_PRESS ? "apretado" : "soltado") + " en " + (int) x[0] + "," + (int) y[0] + " menus=" + Nav.menuMode);
            Nav.show = false;
            if (guides() && Nav.menuMode && !ControlsMenu.isOpen()) {         // recuadro "Controles" de abajo a la izquierda
                float[] c = chipRect();
                double px = x[0] * sx, py = y[0] * sy;
                double[] a0 = vToWin(c[0], c[1]), a1 = vToWin(c[2], c[3]);
                if (px >= a0[0] && px <= a1[0] && py >= a0[1] && py <= a1[1]) { if (action == GLFW_PRESS) toggleMenu("recuadro"); return; }
            }
            if (ControlsMenu.isOpen()) {
                if (action == GLFW_PRESS) {
                    int[] m = menuRect();
                    double nx = (x[0] * sx - m[0]) / m[2], ny = (y[0] * sy - m[1]) / m[3];
                    if (nx >= 0 && nx <= 1 && ny >= 0 && ny <= 1) ControlsMenu.click(nx, ny);
                }
                return;
            }
            if (action == GLFW_PRESS) { down = true; touch(MotionEvent.ACTION_DOWN, x[0], y[0]); }
            else if (action == GLFW_RELEASE) { down = false; touch(MotionEvent.ACTION_UP, x[0], y[0]); }
        });
        glfwSetCursorPosCallback(win, (w, x, y) -> {
            curX = x * sx; curY = y * sy; if (!padSeen && !siempre()) { cursorShown = false; Nav.show = false; }      // el mouse real manda: se oculta el cursor virtual
            if (down && !ControlsMenu.isOpen()) touch(MotionEvent.ACTION_MOVE, x, y);
        });
        glfwSetKeyCallback(win, (w, k, sc, action, mods) -> {
            if (!keyLogged) { keyLogged = true; System.out.println("[teclado] el programa recibe teclas (primera: " + k + ")"); }
            if (action == GLFW_PRESS) {
                if (k >= 290 && k <= 301) System.out.println("[teclado] F" + (k - 289) + " (codigo " + k + ")");
                if (k == GLFW_KEY_F11) { pendingFullscreen = true; return; }
                if (k == GLFW_KEY_F9) { Mods.hideControls = !Mods.hideControls; return; }
                // F1 / F10 / INSERT / Ctrl+K abren el menu
                if (k == GLFW_KEY_F10 || k == GLFW_KEY_F1 || k == 260 || (k == 'K' && (mods & GLFW_MOD_CONTROL) != 0)) { toggleMenu("tecla " + k); return; }
            }
            if (ControlsMenu.isOpen()) { if (action != GLFW_RELEASE) ControlsMenu.key(k, action == GLFW_REPEAT); return; }
            if (action == GLFW_REPEAT) return;
            if (k == 257 && Nav.menuMode && Controls.nav != null && Controls.nav.act(Controls.Act.A, action == GLFW_PRESS, sink)) return;   // Enter = A en los menus
            Controls.keyEvent(k, action == GLFW_PRESS, sink);
        });
    }

    private boolean cursorForced, keyLogged, menuErr, navErr, aViaCursor, padSeen, padWarned;
    private int lastNavCount = -1, mouseLogs;
    private long fpsNs, nextFrameNs;

    private void toggleMenu(String por) {
        try {
            if (ControlsMenu.isOpen()) { ControlsMenu.close(); System.out.println("[menu] controles cerrado (" + por + ")"); }
            else { Controls.releaseAll(sink); down = false; padDown = false; ControlsMenu.open(); System.out.println("[menu] controles abierto (" + por + ")"); }
        } catch (Throwable t) { t.printStackTrace(); }
    }

    /** Joystick: el primer gamepad que GLFW reconozca. La traduccion a acciones la hace Controls (configurable con F10). */
    private void pollGamepad() {
        updateCursor();
        if (Controls.menuRequest) { Controls.menuRequest = false; toggleMenu("joystick"); }
        for (int jid = GLFW_JOYSTICK_1; jid <= GLFW_JOYSTICK_LAST; jid++) {
            if (!glfwJoystickIsGamepad(jid)) {
                if (!padWarned && glfwJoystickPresent(jid)) { padWarned = true; System.out.println("[joystick] hay un control conectado (" + glfwGetJoystickName(jid) + ") pero Windows/GLFW no lo reconoce como mando estandar; probalo en modo XInput/Xbox"); }
                continue;
            }
            try (GLFWGamepadState st = GLFWGamepadState.malloc()) {
                if (!glfwGetGamepadState(jid, st)) continue;
                String gn = glfwGetGamepadName(jid);
                if (gn != null && !gn.equals(lastPadName)) { lastPadName = gn; family = padFamily(gn); System.out.println("[joystick] " + gn + " -> iconos " + family); }
                for (int i = 0; i < padBtn.length; i++) padBtn[i] = st.buttons(i) == GLFW_PRESS;
                for (int i = 0; i < padAx.length; i++) padAx[i] = st.axes(i);
            }
            if (!padSeen) { padSeen = true; cursorShown = true;  if (curX < 0) { curX = winW / 2f; curY = winH / 2f; } }
            Controls.pad(padBtn, padAx, sink);
            return;
        }
        Controls.curVx = Controls.curVy = 0;
    }

    private static String padFamily(String n) {
        String forced = Config.get("joystick.iconos", "auto").toLowerCase();
        if (forced.equals("xbox") || forced.equals("ps") || forced.equals("switch")) return forced;
        n = n.toLowerCase();
        if (n.contains("playstation") || n.contains("ps4") || n.contains("ps5") || n.contains("ps3") || n.contains("dualshock") || n.contains("dualsense") || n.contains("sony") || n.contains("wireless controller")) return "ps";
        if (n.contains("nintendo") || n.contains("switch") || n.contains("pro controller") || n.contains("joy-con")) return "switch";
        return "xbox";
    }

    // ------------------------------------------------------------------ utilidades usadas por GLX
    private static ByteBuffer tmp = MemoryUtil.memAlloc(1 << 20);

    /** Dirección nativa de un Buffer (con posición); copia a memoria directa si es un buffer de heap. */
    public static long addr(Buffer b) {
        if (b == null) return 0;
        int sz = (b instanceof ByteBuffer) ? 1 : (b instanceof ShortBuffer || b instanceof CharBuffer) ? 2 : (b instanceof LongBuffer || b instanceof DoubleBuffer) ? 8 : 4;
        if (b.isDirect()) return MemoryUtil.memAddress0(b) + (long) b.position() * sz;
        int bytes = b.remaining() * sz;
        synchronized (LwjglBackend.class) {
            if (tmp.capacity() < bytes) tmp = MemoryUtil.memRealloc(tmp, bytes);
            tmp.clear();
            if (b instanceof ByteBuffer) tmp.put(((ByteBuffer) b).duplicate());
            else if (b instanceof IntBuffer) tmp.asIntBuffer().put(((IntBuffer) b).duplicate());
            else if (b instanceof FloatBuffer) tmp.asFloatBuffer().put(((FloatBuffer) b).duplicate());
            else if (b instanceof ShortBuffer) tmp.asShortBuffer().put(((ShortBuffer) b).duplicate());
            return MemoryUtil.memAddress(tmp);
        }
    }

    /** GLSL ES -> GLSL 1.20 de escritorio: sin calificadores de precisión. */
    public static String fixShader(String s) {
        s = s.replaceAll("(?m)^\\s*precision\\s+\\w+\\s+\\w+\\s*;", "");
        s = s.replaceAll("\\b(lowp|mediump|highp)\\b", "");
        if (!s.contains("#version")) s = "#version 120\n" + s;
        return s;
    }
}
