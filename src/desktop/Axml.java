package desktop;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Lector mínimo del AndroidManifest binario: paquete, versión y actividad principal. */
public final class Axml {
    public String pkg = "", versionName = "", versionCode = "0", launcher = "";

    public static Axml parse(byte[] d) {
        Axml x = new Axml();
        try { x.read(d); } catch (RuntimeException e) { System.err.println("[axml] " + e); }
        return x;
    }

    private static String[] pool(ByteBuffer b, int off) {
        int hs = b.getShort(off + 2) & 0xffff, count = b.getInt(off + 8), flags = b.getInt(off + 16), start = b.getInt(off + 20);
        boolean utf8 = (flags & 0x100) != 0;
        String[] r = new String[count];
        for (int i = 0; i < count; i++) {
            int p = off + start + b.getInt(off + hs + i * 4);
            if (utf8) {
                int l = b.get(p++) & 0xff; if ((l & 0x80) != 0) p++;
                int n = b.get(p++) & 0xff; if ((n & 0x80) != 0) { n = ((n & 0x7f) << 8) | (b.get(p++) & 0xff); }
                byte[] bs = new byte[n]; for (int k = 0; k < n; k++) bs[k] = b.get(p + k); r[i] = new String(bs, StandardCharsets.UTF_8);
            } else {
                int n = b.getShort(p) & 0xffff; p += 2;
                char[] cs = new char[n]; for (int k = 0; k < n; k++) cs[k] = (char) (b.getShort(p + k * 2) & 0xffff); r[i] = new String(cs);
            }
        }
        return r;
    }

    private void read(byte[] d) {
        ByteBuffer b = ByteBuffer.wrap(d).order(ByteOrder.LITTLE_ENDIAN);
        int pos = b.getShort(2) & 0xffff;
        String[] sp = new String[0]; int[] resIds = new int[0];
        Deque<String> stack = new ArrayDeque<>();
        String activity = null; boolean mainAction = false, launcherCat = false;
        while (pos + 8 <= d.length) {
            int ct = b.getShort(pos) & 0xffff, sz = b.getInt(pos + 4);
            if (sz <= 0) break;
            if (ct == 0x0001) sp = pool(b, pos);
            else if (ct == 0x0180) { int n = (sz - 8) / 4; resIds = new int[n]; for (int i = 0; i < n; i++) resIds[i] = b.getInt(pos + 8 + i * 4); }
            else if (ct == 0x0102) {
                int nameIdx = b.getInt(pos + 20);
                String el = sp[nameIdx];
                int attrStart = b.getShort(pos + 24) & 0xffff, attrCount = b.getShort(pos + 28) & 0xffff;
                Map<String, String> at = new HashMap<>();
                for (int i = 0; i < attrCount; i++) {
                    int a = pos + 16 + attrStart + i * 20;
                    int an = b.getInt(a + 4), raw = b.getInt(a + 8), dtype = b.get(a + 15) & 0xff, data = b.getInt(a + 16);
                    String name = an >= 0 && an < sp.length ? sp[an] : "";
                    if (an >= 0 && an < resIds.length) {
                        switch (resIds[an]) { case 0x0101021b: name = "versionCode"; break; case 0x0101021c: name = "versionName"; break; case 0x01010003: name = "name"; break; case 0x01010202: name = "targetActivity"; break; }
                    }
                    String val = raw >= 0 && raw < sp.length ? sp[raw] : (dtype >= 0x10 && dtype <= 0x1f ? Integer.toString(data) : "");
                    at.put(name, val);
                }
                if (el.equals("manifest")) { pkg = at.getOrDefault("package", ""); versionCode = at.getOrDefault("versionCode", "0"); versionName = at.getOrDefault("versionName", ""); }
                if (el.equals("activity") || el.equals("activity-alias")) { activity = el.equals("activity") ? at.get("name") : at.getOrDefault("targetActivity", at.get("name")); mainAction = launcherCat = false; }
                if (el.equals("action") && "android.intent.action.MAIN".equals(at.get("name"))) mainAction = true;
                if (el.equals("category") && "android.intent.category.LAUNCHER".equals(at.get("name"))) launcherCat = true;
                if (el.equals("intent-filter")) { mainAction = launcherCat = false; }
                stack.push(el);
            } else if (ct == 0x0103) {
                String el = stack.isEmpty() ? "" : stack.pop();
                if (el.equals("intent-filter") && mainAction && launcherCat && activity != null && launcher.isEmpty()) {
                    launcher = activity.startsWith(".") ? pkg + activity : activity.contains(".") ? activity : pkg + "." + activity;
                }
            }
            pos += sz;
        }
    }
}
