package android.os;

import java.util.concurrent.LinkedBlockingQueue;

public class Looper {
    private static final Looper MAIN = new Looper(null);
    private static final ThreadLocal<Looper> TL = new ThreadLocal<>();
    private final LinkedBlockingQueue<Runnable> q = new LinkedBlockingQueue<>();
    private volatile boolean quit;
    private final Thread thread;
    private static final Runnable QUIT = () -> {};
    private Looper(Thread t) { thread = t; }
    public Looper() { this(null); }
    public static Looper getMainLooper() { return MAIN; }
    public static Looper myLooper() { Looper l = TL.get(); return l != null ? l : (desktop.Env.isUi() ? MAIN : null); }
    public static void prepare() { if (TL.get() == null) TL.set(new Looper(Thread.currentThread())); }
    public static void prepareMainLooper() {}
    public static void loop() {
        Looper l = TL.get(); if (l == null) return;
        while (!l.quit) {
            try { Runnable r = l.q.take(); if (r == QUIT) break; r.run(); }
            catch (InterruptedException e) { break; }
            catch (Throwable t) { t.printStackTrace(); }
        }
    }
    public void quit() { quit = true; q.offer(QUIT); }
    public void quitSafely() { quit(); }
    public Thread getThread() { return thread != null ? thread : desktop.Env.uiThread; }
    /** Encola una tarea en este looper (el principal usa la cola de la UI). */
    void enqueue(Runnable r) { if (this == MAIN) desktop.Env.runOnUi(r); else q.offer(r); }
}
