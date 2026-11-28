package desktop;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/** Dibuja las vistas "normales" de Android (p. ej. la pantalla de splash) con Java2D y las deja en un bitmap para superponer sobre OpenGL. */
public final class Overlay {
    public static volatile Bitmap bmp;          // último cuadro terminado
    public static volatile boolean fresh;       // hay un cuadro nuevo para subir a la GPU
    public static volatile boolean active;      // hay alguna vista visible dibujable
    private static final AtomicBoolean busy = new AtomicBoolean();
    private static final Bitmap[] pool = new Bitmap[2];
    private static int next;
    private static long last;

    private static void collect(View v, List<View> out) {
        if (v == null || v.getVisibility() != View.VISIBLE) return;
        if (v instanceof android.opengl.GLSurfaceView) return;
        if (v instanceof ViewGroup) { for (View c : ((ViewGroup) v).children()) collect(c, out); return; }
        if (v.willDraw()) out.add(v);
    }

    /** Se llama en cada cuadro desde el hilo GL. */
    public static void tick() {
        final List<View> vs = new ArrayList<>();
        collect(Env.content, vs);
        active = !vs.isEmpty();
        if (!active) return;
        boolean dirty = bmp == null || bmp.getWidth() != Env.width || bmp.getHeight() != Env.height;
        for (View v : vs) if (v.dirty) dirty = true;
        long now = System.currentTimeMillis();
        if (dirty && now - last >= 66 && busy.compareAndSet(false, true)) {
            last = now;
            Env.runOnUi(() -> {
                try {
                    int w = Math.max(1, Env.width), h = Math.max(1, Env.height);
                    Bitmap b = pool[next];
                    if (b == null || b.getWidth() != w || b.getHeight() != h) b = pool[next] = Bitmap.createBitmap(w, h, null);
                    next ^= 1;
                    b.eraseColor(0);
                    Canvas c = new Canvas(b);
                    for (View v : vs) { v.dirty = false; try { v.onDraw(c); } catch (Throwable t) { t.printStackTrace(); } }
                    bmp = b; fresh = true;
                } finally { busy.set(false); }
            });
        }
    }
}
