package desktop.audio;

/** Reproduce un Ogg ya decodificado (PCM en memoria) dentro del mezclador. Lo usan MediaPlayer y SoundPool. */
public final class Voice implements Mixer.Source {
    private final Ogg.Pcm pcm;
    private double pos;                  // en frames del PCM
    private volatile boolean playing;
    private float vl = 1f, vr = 1f, speed = 1f;
    private int loops;                   // 0 = una vez, -1 = infinito, n = n repeticiones extra
    private Runnable onEnd;

    public Voice(Ogg.Pcm p) { pcm = p; }

    public synchronized void setVolume(float l, float r) { vl = l; vr = r; }
    public synchronized void setSpeed(float s) { speed = s <= 0 ? 1f : s; }
    public synchronized void setLoops(int l) { loops = l; }
    public synchronized void setOnEnd(Runnable r) { onEnd = r; }
    public boolean isPlaying() { return playing; }
    public int durationMs() { return (int) (pcm.frames * 1000L / pcm.rate); }
    public synchronized int positionMs() { return (int) (pos * 1000.0 / pcm.rate); }
    public synchronized void seekMs(int ms) { pos = Math.max(0, Math.min(pcm.frames, ms * (double) pcm.rate / 1000.0)); }

    public synchronized void play() { playing = true; Mixer.add(this); }
    public synchronized void pause() { playing = false; }
    public synchronized void stop() { playing = false; pos = 0; Mixer.remove(this); }
    public synchronized void release() { playing = false; Mixer.remove(this); }

    @Override public boolean mix(float[] acc, int n) {
        Runnable end = null;
        synchronized (this) {
            if (!playing) return true;
            double step = (double) pcm.rate / Mixer.RATE * speed;
            byte[] d = pcm.data; int ch = pcm.channels, fr = pcm.frames;
            for (int i = 0; i < n; i++) {
                int idx = (int) pos;
                if (idx >= fr) {
                    if (loops != 0) { if (loops > 0) loops--; pos = 0; idx = 0; }
                    else { playing = false; end = onEnd; Mixer.remove(this); break; }
                }
                float frac = (float) (pos - idx);
                float l0 = smp(d, idx, 0, ch), r0 = ch > 1 ? smp(d, idx, 1, ch) : l0;
                if (frac > 0f && idx + 1 < fr) {
                    float l1 = smp(d, idx + 1, 0, ch), r1 = ch > 1 ? smp(d, idx + 1, 1, ch) : l1;
                    l0 += (l1 - l0) * frac; r0 += (r1 - r0) * frac;
                }
                acc[2 * i] += l0 * vl; acc[2 * i + 1] += r0 * vr;
                pos += step;
            }
        }
        if (end != null) Mixer.post(end);
        return true;
    }

    private static float smp(byte[] d, int frame, int c, int ch) {
        int o = (frame * ch + c) * 2;
        return (short) ((d[o + 1] << 8) | (d[o] & 0xff)) / 32768f;
    }
}
