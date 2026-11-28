package android.content;

import java.io.*;

public class Context {
    public static final String ACTIVITY_SERVICE = "activity";
    public static final String WINDOW_SERVICE = "window";
    private static android.content.res.Resources RES;
    private static android.content.res.AssetManager ASSETS;
    private static android.content.pm.PackageManager PM;
    public Context() {}
    public Context createConfigurationContext(android.content.res.Configuration c) { return this; }
    public boolean deleteFile(String n) { return new File(filesDir(), n).delete(); }
    public String[] fileList() { String[] l = filesDir().list(); return l == null ? new String[0] : l; }
    public android.content.res.AssetManager getAssets() { if (ASSETS == null) ASSETS = new android.content.res.AssetManager(); return ASSETS; }
    protected File filesDir() { return desktop.Env.dataDir("files"); }
    public File getCacheDir() { return desktop.Env.dataDir("cache"); }
    public File getFilesDir() { return filesDir(); }
    public File getExternalFilesDir(String t) { return desktop.Env.dataDir(t == null ? "ext" : "ext/" + t); }
    public File[] getExternalFilesDirs(String t) { return new File[]{getExternalFilesDir(t)}; }
    public android.content.pm.PackageManager getPackageManager() { if (PM == null) PM = new android.content.pm.PackageManager(); return PM; }
    public String getPackageName() { return desktop.Env.pkg; }
    public android.content.res.Resources getResources() { if (RES == null) RES = new android.content.res.Resources(); return RES; }
    public android.os.Looper getMainLooper() { return android.os.Looper.getMainLooper(); }
    public android.content.Intent registerReceiver(android.content.BroadcastReceiver r, android.content.IntentFilter f) { return null; }
    public void unregisterReceiver(android.content.BroadcastReceiver r) {}
    public String getString(int id) { return getResources().getString(id); }
    public Context getApplicationContext() { return this; }
    private static final java.util.Map<String, Object> SERVICES = new java.util.concurrent.ConcurrentHashMap<>();
    public Object getSystemService(String n) {
        if (n == null) return null;
        if ("activity".equals(n)) return new android.app.ActivityManager();
        if ("window".equals(n)) return new android.view.WindowManager() { };
        Object o = SERVICES.get(n);
        if (o != null) return o;
        String cls = null;
        switch (n) {
            case "display": cls = "android.hardware.display.DisplayManager"; break;
            case "input_method": cls = "android.view.inputmethod.InputMethodManager"; break;
            case "vibrator": cls = "android.os.Vibrator"; break;
            case "wifi": cls = "android.net.wifi.WifiManager"; break;
            case "phone": cls = "android.telephony.TelephonyManager"; break;
            case "clipboard": cls = "android.content.ClipboardManager"; break;
            case "audio": cls = "android.media.AudioManager"; break;
            case "connectivity": cls = "android.net.ConnectivityManager"; break;
            case "layout_inflater": cls = "android.view.LayoutInflater"; break;
            case "power": cls = "android.os.PowerManager"; break;
            case "sensor": cls = "android.hardware.SensorManager"; break;
            case "notification": cls = "android.app.NotificationManager"; break;
        }
        if (cls == null) return null;
        try {
            java.lang.reflect.Constructor<?> k = Class.forName(cls).getDeclaredConstructor();
            k.setAccessible(true);
            o = k.newInstance();
            SERVICES.put(n, o);
            return o;
        } catch (Throwable t) { return null; }
    }
    public FileInputStream openFileInput(String n) throws FileNotFoundException { return new FileInputStream(new File(filesDir(), n)); }
    public FileOutputStream openFileOutput(String n, int mode) throws FileNotFoundException { return new FileOutputStream(new File(filesDir(), n), (mode & 0x8000) != 0); }
    private static final java.util.Map<String, SharedPreferences> PREFS = new java.util.HashMap<>();
    public SharedPreferences getSharedPreferences(String n, int mode) {
        synchronized (PREFS) { SharedPreferences p = PREFS.get(n); if (p == null) { p = new desktop.PrefsImpl(new File(filesDir(), "prefs_" + n + ".properties")); PREFS.put(n, p); } return p; }
    }
    public void startActivity(Intent i) {}
    public android.content.ContentResolver getContentResolver() { return new android.content.ContentResolver(); }
    public android.content.pm.ApplicationInfo getApplicationInfo() {
        android.content.pm.ApplicationInfo a = new android.content.pm.ApplicationInfo();
        a.dataDir = desktop.Env.dataDir("app").getAbsolutePath(); a.packageName = getPackageName();
        a.sourceDir = desktop.Env.data.getAbsolutePath(); a.nativeLibraryDir = a.dataDir; a.targetSdkVersion = 33; a.minSdkVersion = 21;
        return a;
    }
}
