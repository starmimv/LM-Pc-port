package desktop.audio;

import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.sound.sampled.*;

/**
 * Mezclador de audio por software: UNA sola salida (SourceDataLine de JavaSound, 44100 Hz, 16 bit, estereo) a la que se
 * suman todas las "fuentes" (AudioTrack, MediaPlayer, SoundPool). Si no hay placa de sonido, igual avanza el tiempo
 * (salida nula) para que el juego no se quede esperando a que termine un sonido.
 */
public final class Mixer {
    public interface Source {
        /** Suma 'frames' frames estereo (L,R intercalados, rango -1..1) en acc. Devuelve false para que se quite del mezclador. */
        boolean mix(float[] acc, int frames);
    }

    public static final int RATE = 44100;
    private static final int CHUNK = 512;
    private static final CopyOnWriteArrayList<Source> sources = new CopyOnWriteArrayList<>();
    private static Thread thread;
    public static volatile float master = 1f;
    public static volatile boolean enabled = true;
    private static final ExecutorService callbacks = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "AudioCallbacks"); t.setDaemon(true); return t; });

    private Mixer() {}

    public static void add(Source s) { sources.addIfAbsent(s); start(); }
    public static void remove(Source s) { sources.remove(s); }

    /** Ejecuta r en un hilo aparte (los listeners de Android no deben correr dentro del hilo de audio). */
    public static void post(Runnable r) {
        callbacks.execute(() -> { try { r.run(); } catch (Throwable t) { t.printStackTrace(); } });
    }

    private static synchronized void start() {
        if (thread != null) return;
        thread = new Thread(Mixer::loop, "Audio");
        thread.setDaemon(true);
        thread.setPriority(Thread.MAX_PRIORITY);
        thread.start();
    }

    private static SourceDataLine openLine() {
        try {
            javax.sound.sampled.AudioFormat fmt = new javax.sound.sampled.AudioFormat(RATE, 16, 2, true, false);
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, fmt);
            if (!AudioSystem.isLineSupported(info)) { System.out.println("[audio] no hay salida de sonido compatible; el juego sigue sin sonido"); return null; }
            SourceDataLine l = (SourceDataLine) AudioSystem.getLine(info);
            l.open(fmt, RATE * 4 / 10);   // ~100 ms
            l.start();
            System.out.println("[audio] salida de sonido abierta (44100 Hz, estereo)");
            return l;
        } catch (Throwable t) {
            System.out.println("[audio] no se pudo abrir la salida de sonido: " + t);
            return null;
        }
    }

    private static void loop() {
        SourceDataLine line = enabled ? openLine() : null;
        float[] acc = new float[CHUNK * 2];
        byte[] out = new byte[CHUNK * 4];
        long next = System.nanoTime();
        for (;;) {
            Arrays.fill(acc, 0f);
            for (Source s : sources) {
                try { if (!s.mix(acc, CHUNK)) sources.remove(s); }
                catch (Throwable t) { sources.remove(s); t.printStackTrace(); }
            }
            float m = enabled ? master : 0f;
            for (int i = 0, o = 0; i < acc.length; i++) {
                float v = acc[i] * m;
                int x = Math.round(v * 32767f);
                if (x > 32767) x = 32767; else if (x < -32768) x = -32768;
                out[o++] = (byte) x; out[o++] = (byte) (x >> 8);
            }
            if (line != null) {
                try { line.write(out, 0, out.length); }
                catch (Throwable t) { System.out.println("[audio] error de salida, sigo sin sonido: " + t); line = null; }
            } else {
                next += (long) (CHUNK * 1e9 / RATE);
                long wait = next - System.nanoTime();
                if (wait > 0) { try { Thread.sleep(wait / 1_000_000, (int) (wait % 1_000_000)); } catch (InterruptedException e) { return; } }
                else if (wait < -200_000_000L) next = System.nanoTime();
            }
        }
    }
}
