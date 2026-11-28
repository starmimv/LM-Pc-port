package android.opengl;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.LinkedBlockingQueue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

public class GLSurfaceView extends View {
    public static final int RENDERMODE_WHEN_DIRTY = 0, RENDERMODE_CONTINUOUSLY = 1;
    public volatile Renderer renderer;
    public volatile boolean paused = false;   // en PC se dibuja apenas hay ventana
    public final LinkedBlockingQueue<Runnable> events = new LinkedBlockingQueue<>();
    public GLSurfaceView() {}
    public GLSurfaceView(Context c) { super(c); }
    public void onDetachedFromWindow() {}
    public boolean onKeyDown(int k, KeyEvent e) { return false; }
    public boolean onKeyUp(int k, KeyEvent e) { return false; }
    public void onPause() { paused = true; }
    private volatile boolean attached;
    public void attachedToWindow() { attached = true; maybeStart(); }
    private void maybeStart() { if (attached && renderer != null) desktop.GLBackend.ensureStarted(this); }
    public void onResume() { paused = false; maybeStart(); }
    public boolean onTouchEvent(MotionEvent e) { return false; }
    public void queueEvent(Runnable r) { events.add(r); }
    public void setEGLConfigChooser(EGLConfigChooser c) {}
    public void setEGLContextClientVersion(int v) {}
    public void setPreserveEGLContextOnPause(boolean b) {}
    public void setRenderMode(int m) {}
    public void setRenderer(Renderer r) { renderer = r; maybeStart(); }
    public static interface EGLConfigChooser { EGLConfig chooseConfig(EGL10 e, EGLDisplay d); }
    public static interface Renderer {
        void onSurfaceCreated(GL10 g, EGLConfig c);
        void onSurfaceChanged(GL10 g, int w, int h);
        void onDrawFrame(GL10 g);
    }
}
