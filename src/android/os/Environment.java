package android.os;
public class Environment {
    public Environment() {}
    public static String getExternalStorageState() { return "mounted"; }
    public static String getExternalStorageState(java.io.File f) { return "mounted"; }
    public static boolean isExternalStorageEmulated(java.io.File f) { return true; }
    public static java.io.File getExternalStorageDirectory() { return desktop.Env.dataDir("sdcard"); }
}
