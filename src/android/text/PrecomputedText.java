package android.text;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class PrecomputedText {
    public PrecomputedText() {}
    public static android.text.PrecomputedText create(java.lang.CharSequence p0, android.text.PrecomputedText.Params p1) { return null; }
    public int getParagraphCount() { return 0; }
    public int getParagraphEnd(int p0) { return 0; }
    public int getParagraphStart(int p0) { return 0; }
    public java.lang.Object[] getSpans(int p0, int p1, java.lang.Class p2) { return null; }
    public void removeSpan(java.lang.Object p0) {  }
    public void setSpan(java.lang.Object p0, int p1, int p2, int p3) {  }
    public static class Params {
        public Params() {}
        public int getBreakStrategy() { return 0; }
        public int getHyphenationFrequency() { return 0; }
        public android.text.TextDirectionHeuristic getTextDirection() { return null; }
        public android.text.TextPaint getTextPaint() { return null; }
        public static class Builder {
            public Builder() {}
            public Builder(android.text.TextPaint p0) {}
            public android.text.PrecomputedText.Params build() { return desktop.Env.newStub(android.text.PrecomputedText.Params.class); }
            public android.text.PrecomputedText.Params.Builder setBreakStrategy(int p0) { return this; }
            public android.text.PrecomputedText.Params.Builder setHyphenationFrequency(int p0) { return this; }
            public android.text.PrecomputedText.Params.Builder setTextDirection(android.text.TextDirectionHeuristic p0) { return this; }
        }
    }
}
