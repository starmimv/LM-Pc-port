package desktop;

import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;

/** Estado global del "teléfono virtual": carpetas, tamaño de ventana, hilo de UI. */
public final class Env {
    public static File assets = new File("assets");
    public static File res = new File("res");
    public static File gameDir = new File(".");
    public static String pkg = "game", versionName = "";
    public static int versionCode = 0;
    public static volatile Arsc arsc;
    public static volatile ClassLoader gameLoader;
    public static File data = new File("data");
    public static volatile int width = 1280, height = 720;
    public static float density = 1.5f;
    public static volatile Thread uiThread;
    private static final LinkedBlockingQueue<Runnable> queue = new LinkedBlockingQueue<>();

    public static void runOnUi(Runnable r) { queue.add(r); }
    public static boolean isUi() { return Thread.currentThread() == uiThread; }

    /** Bucle del hilo principal de Android (Looper.getMainLooper). */
    public static void uiLoop() {
        uiThread = Thread.currentThread();
        for (;;) {
            try {
                Runnable r = queue.take();
                try { r.run(); } catch (Throwable t) { t.printStackTrace(); }
            } catch (InterruptedException e) { return; }
        }
    }
    public static File dataDir(String sub) { File f = new File(data, sub); f.mkdirs(); return f; }

    public static volatile android.view.View content;
    public static volatile android.app.Activity activity;
    public static void setContent(android.view.View v) { content = v; }
    /** Busca el primer GLSurfaceView en el árbol de vistas actual. */
    public static android.opengl.GLSurfaceView findGlView() { return find(content); }
    private static android.opengl.GLSurfaceView find(android.view.View v) {
        if (v instanceof android.opengl.GLSurfaceView) return (android.opengl.GLSurfaceView) v;
        if (v instanceof android.view.ViewGroup) for (android.view.View c : ((android.view.ViewGroup) v).children()) { android.opengl.GLSurfaceView g = find(c); if (g != null) return g; }
        return null;
    }

    /** Crea una instancia vacia de una clase stub (para Builder.build() y similares). */
    public static <T> T newStub(Class<T> c) {
        try { java.lang.reflect.Constructor<T> k = c.getDeclaredConstructor(); k.setAccessible(true); return k.newInstance(); }
        catch (Throwable t) { return null; }
    }
}
