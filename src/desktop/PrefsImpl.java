package desktop;

import android.content.SharedPreferences;
import java.io.*;
import java.util.Properties;

public class PrefsImpl implements SharedPreferences {
    private final File file; private final Properties p = new Properties();
    public PrefsImpl(File f) { file = f; try (InputStream in = new FileInputStream(f)) { p.load(in); } catch (IOException e) { } }
    public synchronized String getString(String k, String d) { return p.getProperty(k, d); }
    public synchronized int getInt(String k, int d) { if (k.equals("language")) { int o = Config.idioma(); if (o >= 0) return o; } String v = p.getProperty(k); if (v == null) return d; try { return Integer.parseInt(v); } catch (Exception e) { return d; } }
    public synchronized long getLong(String k, long d) { String v = p.getProperty(k); if (v == null) return d; try { return Long.parseLong(v); } catch (Exception e) { return d; } }
    public synchronized float getFloat(String k, float d) { String v = p.getProperty(k); if (v == null) return d; try { return Float.parseFloat(v); } catch (Exception e) { return d; } }
    public synchronized boolean getBoolean(String k, boolean d) { String v = p.getProperty(k); return v == null ? d : Boolean.parseBoolean(v); }
    public Editor edit() { return new Ed(); }
    private class Ed implements Editor {
        private final java.util.HashMap<String, String> m = new java.util.HashMap<>();
        public Editor putString(String k, String v) { m.put(k, v); return this; }
        public Editor putInt(String k, int v) { m.put(k, "" + v); return this; }
        public Editor putLong(String k, long v) { m.put(k, "" + v); return this; }
        public Editor putFloat(String k, float v) { m.put(k, "" + v); return this; }
        public Editor putBoolean(String k, boolean v) { m.put(k, "" + v); return this; }
        public void apply() {
            synchronized (PrefsImpl.this) {
                for (java.util.Map.Entry<String, String> e : m.entrySet()) if (e.getValue() == null) p.remove(e.getKey()); else p.setProperty(e.getKey(), e.getValue());
                try { file.getParentFile().mkdirs(); try (OutputStream o = new FileOutputStream(file)) { p.store(o, null); } } catch (IOException e) { }
            }
        }
    }
}
