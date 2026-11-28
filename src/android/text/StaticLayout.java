package android.text;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class StaticLayout {
    public StaticLayout() {}
    public StaticLayout(java.lang.CharSequence p0, android.text.TextPaint p1, int p2, android.text.Layout.Alignment p3, float p4, float p5, boolean p6) {}
    public int getHeight() { return 0; }
    public int getLineCount() { return 0; }
    public int getLineEnd(int p0) { return 0; }
    public static class Builder {
        public Builder() {}
        public android.text.StaticLayout build() { return desktop.Env.newStub(android.text.StaticLayout.class); }
        public static android.text.StaticLayout.Builder obtain(java.lang.CharSequence p0, int p1, int p2, android.text.TextPaint p3, int p4) { return null; }
        public android.text.StaticLayout.Builder setAlignment(android.text.Layout.Alignment p0) { return this; }
        public android.text.StaticLayout.Builder setBreakStrategy(int p0) { return this; }
        public android.text.StaticLayout.Builder setHyphenationFrequency(int p0) { return this; }
        public android.text.StaticLayout.Builder setIncludePad(boolean p0) { return this; }
        public android.text.StaticLayout.Builder setLineSpacing(float p0, float p1) { return this; }
        public android.text.StaticLayout.Builder setMaxLines(int p0) { return this; }
        public android.text.StaticLayout.Builder setTextDirection(android.text.TextDirectionHeuristic p0) { return this; }
    }
}
