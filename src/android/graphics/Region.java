package android.graphics;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Region {
    public Region() {}
    public Region(android.graphics.Rect p0) {}
    public Region(android.graphics.Region p0) {}
    public boolean contains(int p0, int p1) { return false; }
    public android.graphics.Rect getBounds() { return null; }
    public boolean op(android.graphics.Rect p0, android.graphics.Region.Op p1) { return false; }
    public boolean op(android.graphics.Region p0, android.graphics.Region.Op p1) { return false; }
    public boolean union(android.graphics.Rect p0) { return false; }
    public static class Op {
        public Op() {}
        public static android.graphics.Region.Op DIFFERENCE;
        public static android.graphics.Region.Op INTERSECT;
        public static android.graphics.Region.Op UNION;
        public static android.graphics.Region.Op XOR;
    }
}
