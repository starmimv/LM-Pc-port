package android.media;

import desktop.audio.Mixer;

/**
 * AudioTrack para PC: cada pista tiene un buffer circular que el mezclador (desktop.audio.Mixer) va consumiendo.
 * Imita el comportamiento de Android: write() bloquea mientras el buffer esta lleno y la pista suena (PLAYING),
 * el cabezal de reproduccion avanza con lo consumido y el marcador avisa al listener cuando se alcanza.
 */
public class AudioTrack {
    public static final int PLAYSTATE_STOPPED = 1, PLAYSTATE_PAUSED = 2, PLAYSTATE_PLAYING = 3;
    public static final int STATE_UNINITIALIZED = 0, STATE_INITIALIZED = 1, STATE_NO_STATIC_DATA = 2;
    public static final int MODE_STATIC = 0, MODE_STREAM = 1;
    public static final int SUCCESS = 0, ERROR = -1, ERROR_BAD_VALUE = -2, ERROR_INVALID_OPERATION = -3;
    public static final int WRITE_BLOCKING = 0, WRITE_NON_BLOCKING = 1;

    private final Object lock = new Object();
    private int sampleRate = 44100, channels = 2, encoding = 2, frameBytes = 4;
    private byte[] buf = new byte[4096];
    private int head, tail, count;
    private int state = PLAYSTATE_STOPPED;
    private boolean released, draining;   // draining: stop() en modo stream deja sonar lo ya escrito (como Android)
    private float volL = 1f, volR = 1f;
    private int playbackRate = 44100;
    private double frac;                       // posicion fraccionaria entre dos frames (cambio de velocidad)
    private long consumed;                     // frames consumidos desde el ultimo flush/stop
    private int marker = -1; private boolean markerFired;
    private OnPlaybackPositionUpdateListener listener;
    private final Mixer.Source src = this::mixInto;

    public AudioTrack() { }
    public AudioTrack(int p0, int p1, int p2, int p3, int p4, int p5) { init(p1, p2, p3, p4); }
    public AudioTrack(int p0, int p1, int p2, int p3, int p4, int p5, int p6) { init(p1, p2, p3, p4); }
    public AudioTrack(android.media.AudioAttributes p0, android.media.AudioFormat p1, int p2, int p3, int p4) {
        if (p1 == null) init(44100, AudioFormat.CHANNEL_OUT_STEREO, 2, p2);
        else init(p1.getSampleRate(), p1.getChannelMask(), p1.getEncoding(), p2);
    }

    private void init(int rate, int channelMask, int enc, int bufBytes) {
        sampleRate = rate > 0 ? rate : 44100;
        playbackRate = sampleRate;
        channels = Math.max(1, Math.min(2, Integer.bitCount(channelMask)));
        encoding = enc == 3 ? 3 : enc == 4 ? 4 : 2;
        frameBytes = channels * (encoding == 3 ? 1 : encoding == 4 ? 4 : 2);
        int cap = Math.max(bufBytes, frameBytes * 64);
        cap -= cap % frameBytes;
        buf = new byte[cap];
        Mixer.add(src);
    }

    // ---- escritura
    public int write(byte[] data, int off, int len) {
        if (data == null || len <= 0) return 0;
        int written = 0;
        synchronized (lock) {
            while (written < len && !released) {
                int free = buf.length - count;
                if (free < frameBytes) {
                    if (state != PLAYSTATE_PLAYING) break;
                    try { lock.wait(15); } catch (InterruptedException e) { break; }
                    continue;
                }
                int n = Math.min(Math.min(free, len - written), buf.length - tail);
                if (n >= frameBytes) n -= n % frameBytes;
                System.arraycopy(data, off + written, buf, tail, n);
                tail = (tail + n) % buf.length; count += n; written += n;
            }
        }
        return written;
    }
    public int write(java.nio.ByteBuffer p0, int p1, int p2) {
        byte[] b = new byte[Math.min(p1, p0.remaining())];
        p0.get(b);
        return write(b, 0, b.length);
    }
    public int write(short[] d, int off, int len) {
        byte[] b = new byte[len * 2];
        for (int i = 0; i < len; i++) { b[2 * i] = (byte) d[off + i]; b[2 * i + 1] = (byte) (d[off + i] >> 8); }
        return write(b, 0, b.length) / 2;
    }

    // ---- mezclador
    private boolean mixInto(float[] acc, int frames) {
        Runnable fire = null;
        synchronized (lock) {
            if (released) return false;
            if (state != PLAYSTATE_PLAYING && !draining) return true;
            double step = (double) playbackRate / Mixer.RATE;
            for (int i = 0; i < frames; i++) {
                if (count < frameBytes) break;                      // sin datos: silencio (underrun)
                float l, r;
                float[] a = frameAt(0);
                l = a[0]; r = a[1];
                if (frac > 0 && count >= 2 * frameBytes) {
                    float[] b = frameAt(frameBytes);
                    l += (b[0] - l) * (float) frac; r += (b[1] - r) * (float) frac;
                }
                acc[2 * i] += l * volL; acc[2 * i + 1] += r * volR;
                frac += step;
                while (frac >= 1.0 && count >= frameBytes) {
                    frac -= 1.0; head = (head + frameBytes) % buf.length; count -= frameBytes; consumed++;
                }
                if (count < frameBytes && frac >= 1.0) frac = 0;
            }
            if (draining && count < frameBytes) draining = false;
            lock.notifyAll();
            if (marker >= 0 && !markerFired && consumed >= marker) {
                markerFired = true;
                final OnPlaybackPositionUpdateListener l = listener;
                if (l != null) fire = () -> { if (DBG) System.out.println("[audio-dbg] marcador alcanzado, head=" + consumed); l.onMarkerReached(this); };
            }
        }
        if (fire != null) Mixer.post(fire);
        return true;
    }

    private final float[] tmp = new float[2];
    private float[] frameAt(int byteOff) {
        int o = (head + byteOff) % buf.length;
        if (encoding == 3) { tmp[0] = ((buf[o] & 0xff) - 128) / 128f; tmp[1] = channels > 1 ? ((buf[(o + 1) % buf.length] & 0xff) - 128) / 128f : tmp[0]; }
        else if (encoding == 4) {
            tmp[0] = Float.intBitsToFloat(i32(o));
            tmp[1] = channels > 1 ? Float.intBitsToFloat(i32((o + 4) % buf.length)) : tmp[0];
        } else {
            tmp[0] = s16(o) / 32768f;
            tmp[1] = channels > 1 ? s16((o + 2) % buf.length) / 32768f : tmp[0];
        }
        return tmp;
    }
    private int s16(int o) { return (short) ((buf[(o + 1) % buf.length] << 8) | (buf[o] & 0xff)); }
    private int i32(int o) {
        return (buf[o] & 0xff) | ((buf[(o + 1) % buf.length] & 0xff) << 8) | ((buf[(o + 2) % buf.length] & 0xff) << 16) | ((buf[(o + 3) % buf.length] & 0xff) << 24);
    }

    // ---- control
    private static final boolean DBG = Boolean.getBoolean("lm.audiodebug");
    public void play() { synchronized (lock) { draining = false; } if (DBG) System.out.println("[audio-dbg] AudioTrack.play rate=" + sampleRate + " ch=" + channels + " buf=" + buf.length); synchronized (lock) { if (!released) { state = PLAYSTATE_PLAYING; Mixer.add(src); } } }
    public void pause() { synchronized (lock) { if (state == PLAYSTATE_PLAYING) state = PLAYSTATE_PAUSED; draining = false; lock.notifyAll(); } }
    public void stop() { synchronized (lock) { if (state == PLAYSTATE_PLAYING && count >= frameBytes) draining = true; state = PLAYSTATE_STOPPED; lock.notifyAll(); } }
    public void flush() {
        synchronized (lock) {
            if (state == PLAYSTATE_PLAYING) return;     // Android solo vacia cuando no esta sonando
            draining = false;
            head = tail = count = 0; frac = 0; consumed = 0; markerFired = false; lock.notifyAll();
        }
    }
    public void release() { synchronized (lock) { released = true; draining = false; state = PLAYSTATE_STOPPED; lock.notifyAll(); } Mixer.remove(src); }
    public int setNotificationMarkerPosition(int p0) { if (DBG) System.out.println("[audio-dbg] marker=" + p0); synchronized (lock) { marker = p0; markerFired = false; } return SUCCESS; }
    public void setPlaybackPositionUpdateListener(android.media.AudioTrack.OnPlaybackPositionUpdateListener p0) { synchronized (lock) { listener = p0; } }
    public int setPlaybackRate(int p0) { if (DBG) System.out.println("[audio-dbg] setPlaybackRate " + p0); synchronized (lock) { playbackRate = p0 > 0 ? p0 : sampleRate; } return SUCCESS; }
    public int setStereoVolume(float p0, float p1) { synchronized (lock) { volL = p0; volR = p1; } return SUCCESS; }
    public int setVolume(float p0) { return setStereoVolume(p0, p0); }

    // ---- consultas
    public int getAudioSessionId() { return 0; }
    public int getBufferCapacityInFrames() { return buf.length / frameBytes; }
    public int getBufferSizeInFrames() { return buf.length / frameBytes; }
    public int getChannelCount() { return channels; }
    public static float getMaxVolume() { return 1f; }
    public static int getMinBufferSize(int rate, int channelConfig, int enc) {
        int ch = Math.max(1, Math.min(2, Integer.bitCount(channelConfig)));
        int fb = ch * (enc == 3 ? 1 : enc == 4 ? 4 : 2);
        int frames = Math.max(256, rate / 25);          // ~40 ms
        return frames * fb;
    }
    public static int getNativeOutputSampleRate(int p0) { return 44100; }
    public int getPlayState() { synchronized (lock) { return state; } }
    public int getPlaybackHeadPosition() { synchronized (lock) { return (int) consumed; } }
    public int getPlaybackRate() { synchronized (lock) { return playbackRate; } }
    public int getSampleRate() { return sampleRate; }
    public int getState() { return released ? STATE_UNINITIALIZED : STATE_INITIALIZED; }
    public boolean getTimestamp(android.media.AudioTimestamp p0) { return false; }
    public int getUnderrunCount() { return 0; }
    public static boolean isDirectPlaybackSupported(android.media.AudioFormat p0, android.media.AudioAttributes p1) { return false; }
    public boolean isOffloadedPlayback() { return false; }
    public void registerStreamEventCallback(java.util.concurrent.Executor p0, android.media.AudioTrack.StreamEventCallback p1) { }
    public void setLogSessionId(android.media.metrics.LogSessionId p0) { }
    public void setOffloadDelayPadding(int p0, int p1) { }
    public void setOffloadEndOfStream() { }
    public int setBufferSizeInFrames(int p0) { return p0; }
    public boolean setPreferredDevice(android.media.AudioDeviceInfo p0) { return false; }
    public void unregisterStreamEventCallback(android.media.AudioTrack.StreamEventCallback p0) { }

    public static class Builder {
        private android.media.AudioAttributes attrs; private android.media.AudioFormat fmt; private int bufBytes = 0;
        public Builder() {}
        public android.media.AudioTrack build() {
            int b = bufBytes > 0 ? bufBytes : getMinBufferSize(fmt == null ? 44100 : fmt.getSampleRate(), fmt == null ? 12 : fmt.getChannelMask(), 2);
            return new AudioTrack(attrs, fmt, b, MODE_STREAM, 0);
        }
        public android.media.AudioTrack.Builder setAudioAttributes(android.media.AudioAttributes p0) { attrs = p0; return this; }
        public android.media.AudioTrack.Builder setAudioFormat(android.media.AudioFormat p0) { fmt = p0; return this; }
        public android.media.AudioTrack.Builder setBufferSizeInBytes(int p0) { bufBytes = p0; return this; }
        public android.media.AudioTrack.Builder setOffloadedPlayback(boolean p0) { return this; }
        public android.media.AudioTrack.Builder setPerformanceMode(int p0) { return this; }
        public android.media.AudioTrack.Builder setSessionId(int p0) { return this; }
        public android.media.AudioTrack.Builder setTransferMode(int p0) { return this; }
    }
    public static interface OnPlaybackPositionUpdateListener {
        void onMarkerReached(android.media.AudioTrack t);
        void onPeriodicNotification(android.media.AudioTrack t);
    }
    public static class StreamEventCallback {
        public StreamEventCallback() {}
    }
}
