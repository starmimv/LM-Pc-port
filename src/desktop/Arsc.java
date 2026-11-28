package desktop;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Lector mínimo de resources.arsc: ids, nombres y strings por idioma (lo que necesita Resources). */
public final class Arsc {
    public static final class Entry {
        public int id; public String type, name;
        public final Map<String, String> values = new HashMap<>();   // "" | "es" | "pt-rBR" -> valor
    }
    public final Map<Integer, Entry> byId = new HashMap<>();
    public final Map<String, Integer> byName = new HashMap<>();      // "tipo/nombre" -> id

    private final ByteBuffer b;
    private Arsc(byte[] d) { b = ByteBuffer.wrap(d).order(ByteOrder.LITTLE_ENDIAN); }
    private int u8(int o) { return b.get(o) & 0xff; }
    private int u16(int o) { return b.getShort(o) & 0xffff; }
    private int i32(int o) { return b.getInt(o); }

    public static Arsc parse(byte[] d) {
        Arsc a = new Arsc(d);
        try { a.read(d.length); } catch (RuntimeException e) { System.err.println("[arsc] " + e); }
        return a;
    }

    private void read(int len) {
        int pos = u16(2);
        String[] global = null;
        while (pos + 8 <= len) {
            int ct = u16(pos), sz = i32(pos + 4);
            if (sz <= 0) break;
            if (ct == 0x0001 && global == null) global = pool(pos);
            else if (ct == 0x0200) pkg(pos, sz, global);
            pos += sz;
        }
    }

    private String[] pool(int off) {
        int hs = u16(off + 2), count = i32(off + 8), flags = i32(off + 16), start = i32(off + 20);
        boolean utf8 = (flags & 0x100) != 0;
        String[] r = new String[count];
        for (int i = 0; i < count; i++) {
            int p = off + start + i32(off + hs + i * 4);
            if (utf8) {
                int l = u8(p++); if ((l & 0x80) != 0) p++;
                int n = u8(p++); if ((n & 0x80) != 0) { n = ((n & 0x7f) << 8) | u8(p++); }
                byte[] bs = new byte[n]; b.position(p); b.get(bs); r[i] = new String(bs, StandardCharsets.UTF_8);
            } else {
                int n = u16(p); p += 2; if ((n & 0x8000) != 0) { n = ((n & 0x7fff) << 16) | u16(p); p += 2; }
                char[] cs = new char[n]; for (int k = 0; k < n; k++) cs[k] = (char) u16(p + k * 2); r[i] = new String(cs);
            }
        }
        return r;
    }

    private void pkg(int off, int size, String[] global) {
        int hs = u16(off + 2), pkgId = i32(off + 8);
        String[] types = pool(off + i32(off + 268));
        String[] keys = pool(off + i32(off + 276));
        int pos = off + hs, end = off + size;
        while (pos + 8 <= end) {
            int ct = u16(pos), chs = u16(pos + 2), sz = i32(pos + 4);
            if (sz <= 0) break;
            if (ct == 0x0201) type(pos, chs, pkgId, types, keys, global);
            pos += sz;
        }
    }

    private void type(int c, int hs, int pkgId, String[] types, String[] keys, String[] global) {
        int typeId = u8(c + 8), flags = u8(c + 9), count = i32(c + 12), entriesStart = i32(c + 16);
        int l0 = u8(c + 28), l1 = u8(c + 29), c0 = u8(c + 30), c1 = u8(c + 31);
        String lang = ((l0 & 0x80) != 0 || l0 == 0) ? "" : "" + (char) l0 + (char) l1;
        String cty = (c0 == 0 || (c0 & 0x80) != 0) ? "" : "" + (char) c0 + (char) c1;
        String tag = lang.isEmpty() ? "" : cty.isEmpty() ? lang : lang + "-r" + cty;
        String tname = typeId - 1 < types.length ? types[typeId - 1] : "?";
        for (int i = 0; i < count; i++) {
            int idx, offset;
            if ((flags & 1) != 0) { int v = i32(c + hs + i * 4); idx = v & 0xffff; offset = (v >>> 16) * 4; }
            else { idx = i; offset = i32(c + hs + i * 4); if (offset == -1) continue; }
            int e = c + entriesStart + offset;
            int eflags = u16(e + 2), key = i32(e + 4);
            int id = (pkgId << 24) | (typeId << 16) | idx;
            Entry en = byId.get(id);
            if (en == null) { en = new Entry(); en.id = id; en.type = tname; en.name = key >= 0 && key < keys.length ? keys[key] : "?"; byId.put(id, en); byName.put(tname + "/" + en.name, id); }
            if ((eflags & 1) != 0) continue;     // entrada compleja (map): no la usamos
            int dtype = u8(e + 11), data = i32(e + 12);
            if (dtype == 3 && data >= 0 && data < global.length) en.values.put(tag, global[data]);
        }
    }
}
