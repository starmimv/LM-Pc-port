package android.util;
public class Base64 {
    public static final int DEFAULT = 0, NO_PADDING = 1, NO_WRAP = 2, CRLF = 4, URL_SAFE = 8, NO_CLOSE = 16;
    public Base64() {}
    private static java.util.Base64.Encoder enc(int f) {
        java.util.Base64.Encoder e = (f & URL_SAFE) != 0 ? java.util.Base64.getUrlEncoder() : java.util.Base64.getEncoder();
        return (f & NO_PADDING) != 0 ? e.withoutPadding() : e;
    }
    public static String encodeToString(byte[] in, int flags) {
        String s = enc(flags).encodeToString(in);
        if ((flags & NO_WRAP) == 0) { StringBuilder b = new StringBuilder(); for (int i = 0; i < s.length(); i += 76) b.append(s, i, Math.min(s.length(), i + 76)).append('\n'); return b.toString(); }
        return s;
    }
    public static String encodeToString(byte[] in, int off, int len, int flags) { return encodeToString(java.util.Arrays.copyOfRange(in, off, off + len), flags); }
    public static byte[] encode(byte[] in, int flags) { return encodeToString(in, flags).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1); }
    public static byte[] decode(String s, int flags) {
        s = s.replaceAll("[\\r\\n ]", "");
        return (flags & URL_SAFE) != 0 ? java.util.Base64.getUrlDecoder().decode(s) : java.util.Base64.getDecoder().decode(s);
    }
    public static byte[] decode(byte[] in, int flags) { return decode(new String(in, java.nio.charset.StandardCharsets.ISO_8859_1), flags); }
    public static byte[] decode(byte[] in, int off, int len, int flags) { return decode(java.util.Arrays.copyOfRange(in, off, off + len), flags); }
}
