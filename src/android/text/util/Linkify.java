package android.text.util;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Linkify {
    public Linkify() {}
    public static android.text.util.Linkify.MatchFilter sUrlMatchFilter;
    public static boolean addLinks(android.text.Spannable p0, int p1) { return false; }
    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2) { return false; }
    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify.MatchFilter p3, android.text.util.Linkify.TransformFilter p4) { return false; }
    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify.MatchFilter p4, android.text.util.Linkify.TransformFilter p5) { return false; }
    public static boolean addLinks(android.widget.TextView p0, int p1) { return false; }
    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2) {  }
    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify.MatchFilter p3, android.text.util.Linkify.TransformFilter p4) {  }
    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify.MatchFilter p4, android.text.util.Linkify.TransformFilter p5) {  }
    public static interface MatchFilter {
        default boolean acceptMatch(java.lang.CharSequence p0, int p1, int p2) { return false; }
    }
    public static interface TransformFilter {
        default java.lang.String transformUrl(java.util.regex.Matcher p0, java.lang.String p1) { return null; }
    }
}
