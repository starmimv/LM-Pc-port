package android.media;

import desktop.audio.Mixer;
import desktop.audio.Ogg;
import desktop.audio.Voice;
import java.io.FileDescriptor;
import java.io.FileInputStream;

/**
 * MediaPlayer para PC: lee el OGG completo, lo decodifica con el decodificador del juego (en memoria) y lo reproduce
 * por el mezclador. Soporta pausa, seekTo, volumen, listeners y encadenar con setNextMediaPlayer (musica sin cortes).
 */
public class MediaPlayer {
    private byte[] data;
    private volatile Voice voice;
    private volatile boolean preparing, prepared, startWhenReady, released;
    private volatile int pendingSeek = -1;
    private float vl = 1f, vr = 1f;
    private boolean looping;
    private volatile MediaPlayer next;
    private OnCompletionListener onCompletion;
    private OnPreparedListener onPrepared;
    private OnErrorListener onError;

    public MediaPlayer() {}

    // ---- fuente
    public void setDataSource(FileDescriptor fd, long off, long len) {
        try {
            FileInputStream in = new FileInputStream(fd);   // el AssetFileDescriptor lo cierra el juego, asi que se lee ya
            long skipped = 0; while (skipped < off) { long s = in.skip(off - skipped); if (s <= 0) break; skipped += s; }
            java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream(1 << 20);
            byte[] b = new byte[1 << 16]; long left = len > 0 ? len : Long.MAX_VALUE;
            while (left > 0) { int n = in.read(b, 0, (int) Math.min(b.length, left)); if (n < 0) break; bo.write(b, 0, n); left -= n; }
            data = bo.toByteArray();
        } catch (Exception e) { data = null; System.out.println("[audio] MediaPlayer: no se pudo leer la fuente: " + e); }
    }
    public void setDataSource(android.content.Context p0, android.net.Uri p1) { }

    // ---- preparacion
    public void prepare() {
        decode();
        fireStateChange();
    }
    public void prepareAsync() {
        if (preparing || prepared) return;
        preparing = true;
        Thread t = new Thread(() -> { decode(); fireStateChange(); }, "MediaPlayer-decode");
        t.setDaemon(true); t.setPriority(Thread.NORM_PRIORITY - 1); t.start();
    }
    private void decode() {
        byte[] d = data;
        if (d == null || released) { preparing = false; return; }
        try {
            Voice v = new Voice(Ogg.decode(d));
            v.setVolume(vl, vr);
            v.setLoops(looping ? -1 : 0);
            v.setOnEnd(this::completed);
            if (pendingSeek >= 0) v.seekMs(pendingSeek);
            voice = v;
            prepared = true;
            System.out.println("[audio] musica lista: " + (v.durationMs() / 1000) + " s");
        } catch (Throwable t) {
            System.out.println("[audio] MediaPlayer: no se pudo decodificar la musica: " + t);
            final OnErrorListener e = onError;
            if (e != null) Mixer.post(() -> e.onError(this, 1, 0));
        }
        preparing = false;
    }
    private void fireStateChange() {
        if (!prepared) return;
        final OnPreparedListener l = onPrepared;
        if (l != null) Mixer.post(() -> l.onPrepared(this));
        if (startWhenReady) { startWhenReady = false; start(); }
    }

    private void completed() {
        MediaPlayer n = next;
        if (n != null && !n.released) n.start();
        final OnCompletionListener l = onCompletion;
        if (l != null) l.onCompletion(this);
    }

    // ---- control
    public void start() {
        Voice v = voice;
        System.out.println("[audio] musica: start (" + (v == null ? "esperando decodificacion" : v.durationMs() / 1000 + " s") + ")");
        if (v == null) { startWhenReady = true; return; }
        v.play();
    }
    public void pause() { Voice v = voice; if (v != null) v.pause(); startWhenReady = false; }
    public void stop() { Voice v = voice; if (v != null) v.stop(); startWhenReady = false; }
    public void reset() { Voice v = voice; if (v != null) v.release(); voice = null; data = null; prepared = false; preparing = false; startWhenReady = false; pendingSeek = -1; next = null; }
    public void release() { released = true; reset(); onCompletion = null; onPrepared = null; onError = null; }
    public void seekTo(int ms) { Voice v = voice; if (v != null) v.seekMs(ms); else pendingSeek = ms; }
    public boolean isPlaying() { Voice v = voice; return v != null && v.isPlaying(); }
    public int getCurrentPosition() { Voice v = voice; return v == null ? Math.max(0, pendingSeek) : v.positionMs(); }
    public int getDuration() { Voice v = voice; return v == null ? 0 : v.durationMs(); }
    public void setVolume(float l, float r) { vl = l; vr = r; Voice v = voice; if (v != null) v.setVolume(l, r); }
    public void setLooping(boolean b) { looping = b; Voice v = voice; if (v != null) v.setLoops(b ? -1 : 0); }
    public boolean isLooping() { return looping; }
    public void setNextMediaPlayer(android.media.MediaPlayer p0) { next = p0; }

    // ---- listeners y cosas de video que no se usan
    public void setOnCompletionListener(android.media.MediaPlayer.OnCompletionListener p0) { onCompletion = p0; }
    public void setOnPreparedListener(android.media.MediaPlayer.OnPreparedListener p0) { onPrepared = p0; }
    public void setOnErrorListener(android.media.MediaPlayer.OnErrorListener p0) { onError = p0; }
    public void setOnBufferingUpdateListener(android.media.MediaPlayer.OnBufferingUpdateListener p0) { }
    public void setOnInfoListener(android.media.MediaPlayer.OnInfoListener p0) { }
    public void setOnVideoSizeChangedListener(android.media.MediaPlayer.OnVideoSizeChangedListener p0) { }
    public android.os.PersistableBundle getMetrics() { return null; }
    public android.media.MediaPlayer.TrackInfo[] getTrackInfo() { return null; }
    public int getVideoHeight() { return 0; }
    public int getVideoWidth() { return 0; }
    public void setAudioStreamType(int p0) { }
    public void setScreenOnWhilePlaying(boolean p0) { }
    public void setSurface(android.view.Surface p0) { }

    public static interface OnBufferingUpdateListener {
    }
    public static interface OnCompletionListener {
        void onCompletion(android.media.MediaPlayer m);
    }
    public static interface OnErrorListener {
        boolean onError(android.media.MediaPlayer m, int a, int b);
    }
    public static interface OnInfoListener {
    }
    public static interface OnPreparedListener {
        void onPrepared(android.media.MediaPlayer m);
    }
    public static interface OnVideoSizeChangedListener {
    }
    public static class TrackInfo {
        public TrackInfo() {}
        public android.media.MediaFormat getFormat() { return null; }
        public int getTrackType() { return 0; }
    }
}
