package desktop;

import java.io.*;
import java.nio.file.Files;
import java.util.*;
import java.util.zip.*;

/** Importa un .apk de la carpeta roms/: assets, recursos, manifest y dex -> jar (dex2jar). */
public final class Importer {
    private static void copy(ZipFile z, ZipEntry e, File out) throws IOException {
        out.getParentFile().mkdirs();
        try (InputStream in = z.getInputStream(e); OutputStream o = new FileOutputStream(out)) {
            byte[] buf = new byte[1 << 16]; int n;
            try { while ((n = in.read(buf)) > 0) o.write(buf, 0, n); }
            catch (ZipException ex) { /* CRC malo en APKs modificados: se conserva lo leído */ }
        }
    }
    private static byte[] bytes(ZipFile z, ZipEntry e) throws IOException {
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        try (InputStream in = z.getInputStream(e)) { byte[] buf = new byte[1 << 16]; int n; try { while ((n = in.read(buf)) > 0) bo.write(buf, 0, n); } catch (ZipException ex) { } }
        return bo.toByteArray();
    }

    public static void run(File apk, File gdir, File tools) throws Exception { run(apk, gdir, tools, n -> { }); }

    /** step: 1 = extrayendo/decompilando el APK, 2 = convirtiendo el codigo (compilacion). */
    public static void run(File apk, File gdir, File tools, java.util.function.IntConsumer step) throws Exception {
        step.accept(1);
        System.out.println("[importar] " + apk.getName() + " -> " + gdir);
        gdir.mkdirs();
        List<String> dex = new ArrayList<>();
        try (ZipFile z = new ZipFile(apk)) {
            Enumeration<? extends ZipEntry> en = z.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                String n = e.getName();
                if (e.isDirectory() || n.contains("..")) continue;
                if (n.equals("AndroidManifest.xml")) {
                    Axml x = Axml.parse(bytes(z, e));
                    Properties p = new Properties();
                    p.setProperty("package", x.pkg); p.setProperty("versionCode", x.versionCode); p.setProperty("versionName", x.versionName); p.setProperty("main", x.launcher);
                    try (OutputStream o = new FileOutputStream(new File(gdir, "manifest.properties"))) { p.store(o, null); }
                } else if (n.equals("resources.arsc")) copy(z, e, new File(gdir, "resources.arsc"));
                else if (n.matches("classes\\d*\\.dex")) { copy(z, e, new File(gdir, n)); dex.add(n); }
                else if (n.startsWith("assets/")) copy(z, e, new File(gdir, n));
                else if (n.startsWith("res/")) copy(z, e, new File(gdir, n));
                else if (n.startsWith("META-INF/") || n.startsWith("lib/")) { }
                else copy(z, e, new File(gdir, "resources/" + n));   // shaders, .properties, etc. -> classpath
            }
        }
        step.accept(2);
        File lib = new File(tools, "dex2jar/lib");
        String java = new File(System.getProperty("java.home"), "bin/java").getPath();
        for (String d : dex) {
            File jar = new File(gdir, d.replace(".dex", ".jar"));
            List<String> cmd = Arrays.asList(java, "-Xmx2g", "-cp", lib.getAbsolutePath() + File.separator + "*", "com.googlecode.dex2jar.tools.Dex2jarCmd", "--force", "-o", jar.getAbsolutePath(), new File(gdir, d).getAbsolutePath());
            System.out.println("[importar] dex2jar " + d);
            Process pr = new ProcessBuilder(cmd).inheritIO().start();
            pr.waitFor();
            if (!jar.exists()) throw new IOException("dex2jar no generó " + jar);
            new File(gdir, d).delete();
        }
        Files.write(new File(gdir, ".imported").toPath(), "ok".getBytes());
        System.out.println("[importar] listo");
    }
}
