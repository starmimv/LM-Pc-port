package android.media;

import desktop.audio.Ogg;
import desktop.audio.Voice;
import java.util.ArrayList;
import java.util.List;

/** SoundPool para PC: carga los OGG decodificados en memoria y cada play() crea una voz en el mezclador. */
public class SoundPool {
    private final List<Ogg.Pcm> sounds = new ArrayList<>();
    private final java.util.Map<Integer, Voice> voices = new java.util.HashMap<>();
    private int nextStream = 1;
    private volatile boolean released;

    public SoundPool() {}
    public SoundPool(int p0, int p1, int p2) {}

    public int load(android.content.res.AssetFileDescriptor p0, int p1) {
        try {
            Ogg.Pcm pcm = Ogg.decode(p0.readAll());
            synchronized (sounds) { sounds.add(pcm); return sounds.size(); }
        } catch (Throwable t) { System.out.println("[audio] SoundPool: no se pudo cargar: " + t); return 0; }
    }
    public int play(int id, float l, float r, int prio, int loop, float rate) {
        if (released || id <= 0) return 0;
        Ogg.Pcm pcm; synchronized (sounds) { if (id > sounds.size()) return 0; pcm = sounds.get(id - 1); }
        Voice v = new Voice(pcm);
        v.setVolume(l, r); v.setLoops(loop); v.setSpeed(rate);
        int sid;
        synchronized (voices) {
            voices.values().removeIf(x -> !x.isPlaying());
            sid = nextStream++; voices.put(sid, v);
        }
        v.play();
        return sid;
    }
    public void stop(int streamId) { synchronized (voices) { Voice v = voices.get(streamId); if (v != null) v.stop(); } }
    public void release() { released = true; synchronized (voices) { for (Voice v : voices.values()) v.release(); voices.clear(); } }

    public static class Builder {
        public Builder() {}
        public android.media.SoundPool build() { return new SoundPool(); }
        public android.media.SoundPool.Builder setAudioAttributes(android.media.AudioAttributes p0) { return this; }
        public android.media.SoundPool.Builder setMaxStreams(int p0) { return this; }
    }
}
