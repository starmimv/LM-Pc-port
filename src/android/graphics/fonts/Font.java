package android.graphics.fonts;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Font {
    public Font() {}
    public android.graphics.fonts.FontStyle getStyle() { return null; }
    public static class Builder {
        public Builder() {}
        public Builder(android.content.res.Resources p0, int p1) {}
        public Builder(android.os.ParcelFileDescriptor p0) {}
        public android.graphics.fonts.Font build() { return desktop.Env.newStub(android.graphics.fonts.Font.class); }
        public android.graphics.fonts.Font.Builder setFontVariationSettings(java.lang.String p0) { return this; }
        public android.graphics.fonts.Font.Builder setSlant(int p0) { return this; }
        public android.graphics.fonts.Font.Builder setTtcIndex(int p0) { return this; }
        public android.graphics.fonts.Font.Builder setWeight(int p0) { return this; }
    }
}
