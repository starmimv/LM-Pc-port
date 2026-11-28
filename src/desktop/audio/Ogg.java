package desktop.audio;

import java.io.ByteArrayInputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Decodifica OGG usando el propio decodificador del juego (com.jcraft.oggdecoder.OggDecoder), por reflexion. */
public final class Ogg {
    /** PCM de 16 bit little-endian, intercalado. */
    public static final class Pcm {
        public final byte[] data; public final int rate, channels, frames;
        Pcm(byte[] d, int r, int c) { data = d; rate = r; channels = Math.max(1, c); frames = d.length / (2 * channels); }
    }

    private static final Map<Long, SoftReference<Pcm>> cache = new HashMap<>();

    private Ogg() {}

    public static Pcm decode(byte[] ogg) throws Exception {
        long key = ((long) Arrays.hashCode(ogg) << 32) ^ ogg.length;
        synchronized (cache) {
            SoftReference<Pcm> r = cache.get(key);
            Pcm p = r == null ? null : r.get();
            if (p != null) return p;
        }
        ClassLoader L = desktop.Env.gameLoader != null ? desktop.Env.gameLoader : Ogg.class.getClassLoader();
        Pcm p = decodeWith(L, ogg);
        synchronized (cache) {
            if (cache.size() > 24) cache.clear();
            cache.put(key, new SoftReference<>(p));
        }
        return p;
    }

    static Pcm decodeWith(ClassLoader L, byte[] ogg) throws Exception {
        Class<?> dc = Class.forName("com.jcraft.oggdecoder.OggDecoder", true, L);
        Object dec = dc.getDeclaredConstructor().newInstance();
        Object od;
        try { od = dc.getMethod("getData", java.io.InputStream.class).invoke(dec, new ByteArrayInputStream(ogg)); }
        catch (java.lang.reflect.InvocationTargetException e) { throw e.getCause() instanceof Exception ? (Exception) e.getCause() : e; }
        Class<?> oc = od.getClass();
        ByteBuffer bb = (ByteBuffer) oc.getField("data").get(od);
        int rate = oc.getField("rate").getInt(od), ch = oc.getField("channels").getInt(od);
        byte[] arr;
        if (bb.hasArray()) {
            arr = bb.array();
            int lim = bb.arrayOffset() + bb.limit();
            if (bb.arrayOffset() != 0 || (lim > 0 && lim < arr.length)) arr = Arrays.copyOfRange(arr, bb.arrayOffset(), lim);
        } else { arr = new byte[bb.remaining()]; bb.duplicate().get(arr); }
        return new Pcm(arr, rate, ch);
    }
}
