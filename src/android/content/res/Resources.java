package android.content.res;

import java.io.*;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

/** Resources sobre la carpeta res/ (jadx): ids de public.xml + strings.xml por idioma. */
public class Resources {
    public static class Theme { public Theme() {} }
    public static class NotFoundException extends RuntimeException {
        public NotFoundException() {}
        public NotFoundException(String m) { super(m); }
    }
    private static final Map<Integer, String[]> ids = new HashMap<>();      // id -> {tipo, nombre}
    private static final Map<String, Integer> byName = new HashMap<>();     // tipo/nombre -> id
    private static final Map<String, Map<String, String>> strings = new HashMap<>(); // carpeta -> nombre -> valor
    private static boolean loaded;
    private Configuration conf = new Configuration();
    private final AssetManager assets = new AssetManager();

    public Resources() { load(); }

    private static synchronized void load() {
        if (loaded) return; loaded = true;
        desktop.Arsc a = desktop.Env.arsc;
        if (a == null) return;
        for (desktop.Arsc.Entry e : a.byId.values()) ids.put(e.id, new String[]{e.type, e.name});
        byName.putAll(a.byName);
    }
    private static Document doc(File f) throws Exception {
        DocumentBuilderFactory fac = DocumentBuilderFactory.newInstance();
        return fac.newDocumentBuilder().parse(f);
    }
    private String[] dirs() {
        Locale l = conf.locale == null ? Locale.getDefault() : conf.locale;
        String lang = l.getLanguage(), c = l.getCountry();
        List<String> d = new ArrayList<>();
        if (!c.isEmpty()) d.add("values-" + lang + "-r" + c);
        d.add("values-" + lang);
        d.add("values");
        return d.toArray(new String[0]);
    }
    public static Resources getSystem() { return new Resources(); }
    public String getResourceEntryName(int id) {
        desktop.Arsc.Entry e = desktop.Env.arsc == null ? null : desktop.Env.arsc.byId.get(id);
        if (e == null) throw new NotFoundException("id 0x" + Integer.toHexString(id));
        return e.name;
    }
    public String getString(int id) {
        desktop.Arsc.Entry e = desktop.Env.arsc == null ? null : desktop.Env.arsc.byId.get(id);
        if (e == null || !e.type.equals("string")) throw new NotFoundException("string id 0x" + Integer.toHexString(id));
        Locale l = conf.locale == null ? Locale.getDefault() : conf.locale;
        String[] tags = { l.getLanguage() + "-r" + l.getCountry(), l.getLanguage(), "" };
        for (String t : tags) { String v = e.values.get(t); if (v != null) return v; }
        throw new NotFoundException("string " + e.name);
    }
    public int getIdentifier(String name, String type, String pkg) { Integer v = byName.get(type + "/" + name); return v == null ? 0 : v; }
    public InputStream openRawResource(int id) {
        String[] e = ids.get(id);
        if (e == null) throw new NotFoundException("raw id");
        File dir = new File(desktop.Env.res, e[0]);
        File[] fs = dir.listFiles();
        if (fs != null) for (File f : fs) {
            String n = f.getName(); int dot = n.lastIndexOf('.');
            if ((dot < 0 ? n : n.substring(0, dot)).equals(e[1])) try { return new FileInputStream(f); } catch (IOException ex) { break; }
        }
        throw new NotFoundException("raw " + e[1]);
    }
    public AssetManager getAssets() { return assets; }
    public Configuration getConfiguration() { return conf; }
    public void updateConfiguration(Configuration c, android.util.DisplayMetrics m) { if (c != null) conf = c; }
    public android.util.DisplayMetrics getDisplayMetrics() {
        android.util.DisplayMetrics m = new android.util.DisplayMetrics();
        m.density = desktop.Env.density; m.widthPixels = desktop.Env.width; m.heightPixels = desktop.Env.height; return m;
    }
}
