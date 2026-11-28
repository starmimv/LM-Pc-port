package android.text;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface InputFilter {
    default CharSequence filter(CharSequence s, int a, int b, android.text.Spanned d, int c, int e) { return null; }
    public static class AllCaps implements android.text.InputFilter {
        public AllCaps() {}
    }
    public static class LengthFilter implements android.text.InputFilter {
        public LengthFilter() {}
        public LengthFilter(int p0) {}
    }
}
