package android.text;

public class TextUtils {
    public TextUtils() {}
    public static android.os.Parcelable.Creator CHAR_SEQUENCE_CREATOR;
    public static java.lang.CharSequence concat(java.lang.CharSequence[] p) {
        StringBuilder b = new StringBuilder(); for (CharSequence c : p) if (c != null) b.append(c); return b.toString();
    }
    public static boolean equals(CharSequence a, CharSequence b) {
        if (a == b) return true; if (a == null || b == null) return false; return a.toString().equals(b.toString());
    }
    public static int getLayoutDirectionFromLocale(java.util.Locale l) { return 0; }
    public static int getTrimmedLength(CharSequence s) { return s.toString().trim().length(); }
    public static String htmlEncode(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
    public static int indexOf(CharSequence s, char ch, int start, int end) {
        for (int i = Math.max(0, start); i < Math.min(end, s.length()); i++) if (s.charAt(i) == ch) return i; return -1;
    }
    public static boolean isDigitsOnly(CharSequence s) {
        for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return false; return true;
    }
    public static boolean isEmpty(CharSequence s) { return s == null || s.length() == 0; }
    public static String join(CharSequence d, Iterable t) {
        StringBuilder b = new StringBuilder(); boolean f = true;
        for (Object o : t) { if (!f) b.append(d); f = false; b.append(o); } return b.toString();
    }
    public static String join(CharSequence d, Object[] t) { return join(d, java.util.Arrays.asList(t)); }
    public static String[] split(String s, String regex) { return s.length() == 0 ? new String[0] : s.split(regex, -1); }
    public static String substring(CharSequence s, int a, int b) { return s.toString().substring(a, b); }
    public static void writeToParcel(CharSequence s, android.os.Parcel p, int f) {}
    public static class TruncateAt {
        public TruncateAt() {}
        public static android.text.TextUtils.TruncateAt END = new TruncateAt();
    }
}
