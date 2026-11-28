package android.content.pm;
public class PackageManager {
    public PackageManager() {}
    public boolean hasSystemFeature(String f) { return false; }
    public java.util.List queryIntentActivities(android.content.Intent i, int flags) { return new java.util.ArrayList(); }
    public ApplicationInfo getApplicationInfo(String pkg, int flags) throws NameNotFoundException { ApplicationInfo a = new ApplicationInfo(); a.packageName = pkg; return a; }
    public android.graphics.drawable.Drawable getApplicationIcon(ApplicationInfo a) { return null; }
    public PackageInfo getPackageInfo(String pkg, int flags) throws NameNotFoundException { return new PackageInfo(); }
    public static class NameNotFoundException extends Exception {
        public NameNotFoundException() {}
    }
}
