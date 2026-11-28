package desktop;

import java.util.concurrent.atomic.AtomicBoolean;

/** Puente entre el GLSurfaceView (sin dependencias) y la implementación LWJGL (ventana, contexto, entrada). */
public interface GLBackend {
    /** Arranca el hilo de render para la vista. */
    void start(android.opengl.GLSurfaceView view);

    AtomicBoolean STARTED = new AtomicBoolean(false);

    static void ensureStarted(android.opengl.GLSurfaceView v) {
        if (!STARTED.compareAndSet(false, true)) return;
        try {
            ((GLBackend) Class.forName("desktop.LwjglBackend").getDeclaredConstructor().newInstance()).start(v);
        } catch (Throwable t) { t.printStackTrace(); }
    }
}
