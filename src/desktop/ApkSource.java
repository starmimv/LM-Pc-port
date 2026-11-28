package desktop;

import java.io.*;
import java.util.*;
import java.util.zip.*;

/** Acepta .apk y tambien .xapk / .apks / .apkm (zip con el apk base adentro): devuelve el .apk a convertir. */
public final class ApkSource {
    private ApkSource() {}

    public static boolean accepts(String name) {
        String n = name.toLowerCase();
        return n.endsWith(".apk") || n.endsWith(".xapk") || n.endsWith(".apks") || n.endsWith(".apkm");
    }

    public static File resolve(File f, File tmpDir) throws IOException {
        String n = f.getName().toLowerCase();
        if (n.endsWith(".apk")) return f;
        tmpDir.mkdirs();
        try (ZipFile z = new ZipFile(f)) {
            String pkg = null;
            ZipEntry mf = z.getEntry("manifest.json");
            if (mf != null) {
                String js = new String(z.getInputStream(mf).readAllBytes(), "UTF-8");
                java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"package_name\"\\s*:\\s*\"([^\"]+)\"").matcher(js);
                if (m.find()) pkg = m.group(1);
            }
            ZipEntry best = null;
            for (Enumeration<? extends ZipEntry> en = z.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                String en0 = e.getName().toLowerCase();
                if (!en0.endsWith(".apk") || en0.contains("config.") || en0.contains("split_")) continue;
                if (pkg != null && e.getName().equals(pkg + ".apk")) { best = e; break; }
                if (best == null || e.getSize() > best.getSize()) best = e;
            }
            if (best == null) throw new IOException("No encontre el .apk principal dentro de " + f.getName());
            File out = new File(tmpDir, "base.apk");
            try (InputStream in = z.getInputStream(best); OutputStream o = new FileOutputStream(out)) { in.transferTo(o); }
            return out;
        }
    }
}
