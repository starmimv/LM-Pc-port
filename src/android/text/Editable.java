package android.text;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface Editable extends java.lang.CharSequence {
    default void clear() {  }
    default android.text.Editable delete(int p0, int p1) { return null; }
    default int getSpanEnd(java.lang.Object p0) { return 0; }
    default int getSpanStart(java.lang.Object p0) { return 0; }
    default java.lang.Object[] getSpans(int p0, int p1, java.lang.Class p2) { return null; }
    default android.text.Editable insert(int p0, java.lang.CharSequence p1) { return null; }
    default int length() { return 0; }
    default android.text.Editable replace(int p0, int p1, java.lang.CharSequence p2) { return null; }
    public static class Factory {
        public Factory() {}
        public android.text.Editable newEditable(java.lang.CharSequence p0) { return null; }
    }
}
