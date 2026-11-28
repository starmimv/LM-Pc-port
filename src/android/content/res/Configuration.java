package android.content.res;
public class Configuration {
    public java.util.Locale locale = java.util.Locale.getDefault();
    public int orientation = 2;   // landscape
    public Configuration() {}
    public Configuration(Configuration o) { if (o != null) locale = o.locale; }
    public void setLocale(java.util.Locale l) { locale = l; }
}
