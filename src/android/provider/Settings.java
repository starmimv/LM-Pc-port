package android.provider;

public class Settings {
    public Settings() {}
    public static class Global {
        public Global() {}
        public static int getInt(android.content.ContentResolver r, String n, int d) { return d; }
    }
    public static class Secure {
        public Secure() {}
        public static int getInt(android.content.ContentResolver r, String n, int d) { return d; }
        public static String getString(android.content.ContentResolver r, String n) { return "desktop0000000001"; }
    }
    public static class System {
        public System() {}
        public static android.net.Uri CONTENT_URI;
        public static android.net.Uri DEFAULT_NOTIFICATION_URI;
    }
}
