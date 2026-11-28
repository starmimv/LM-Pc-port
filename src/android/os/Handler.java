package android.os;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Handler {
    private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(r -> { Thread t = new Thread(r, "Handler-timer"); t.setDaemon(true); return t; });
    private final Looper looper;
    private final ConcurrentHashMap<Runnable, ScheduledFuture<?>> pending = new ConcurrentHashMap<>();
    public Handler() { Looper l = Looper.myLooper(); looper = l != null ? l : Looper.getMainLooper(); }
    public Handler(Looper l) { looper = l != null ? l : Looper.getMainLooper(); }
    public Looper getLooper() { return looper; }
    public boolean post(Runnable r) { looper.enqueue(r); return true; }
    public boolean postAtFrontOfQueue(Runnable r) { looper.enqueue(r); return true; }
    public boolean postDelayed(Runnable r, long ms) {
        if (ms <= 0) return post(r);
        ScheduledFuture<?> f = TIMER.schedule(() -> { pending.remove(r); looper.enqueue(r); }, ms, TimeUnit.MILLISECONDS);
        pending.put(r, f); return true;
    }
    public void removeCallbacks(Runnable r) { ScheduledFuture<?> f = pending.remove(r); if (f != null) f.cancel(false); }
    public void removeCallbacksAndMessages(Object o) { for (ScheduledFuture<?> f : pending.values()) f.cancel(false); pending.clear(); }
    public void dispatchMessage(Message m) { handleMessage(m); }
    public void handleMessage(Message m) {}
    public boolean sendMessage(Message m) { post(() -> handleMessage(m)); return true; }
    public boolean sendEmptyMessage(int w) { Message m = new Message(); m.what = w; return sendMessage(m); }
}
