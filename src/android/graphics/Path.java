package android.graphics;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Path {
    public Path() {}
    public Path(android.graphics.Path p0) {}
    public void addPath(android.graphics.Path p0, android.graphics.Matrix p1) {  }
    public float[] approximate(float p0) { return null; }
    public void close() {  }
    public void cubicTo(float p0, float p1, float p2, float p3, float p4, float p5) {  }
    public void lineTo(float p0, float p1) {  }
    public void moveTo(float p0, float p1) {  }
    public void offset(float p0, float p1) {  }
    public boolean op(android.graphics.Path p0, android.graphics.Path.Op p1) { return false; }
    public boolean op(android.graphics.Path p0, android.graphics.Path p1, android.graphics.Path.Op p2) { return false; }
    public void quadTo(float p0, float p1, float p2, float p3) {  }
    public void rCubicTo(float p0, float p1, float p2, float p3, float p4, float p5) {  }
    public void rLineTo(float p0, float p1) {  }
    public void rMoveTo(float p0, float p1) {  }
    public void rQuadTo(float p0, float p1, float p2, float p3) {  }
    public void reset() {  }
    public void rewind() {  }
    public void setFillType(android.graphics.Path.FillType p0) {  }
    public static class FillType {
        public FillType() {}
        public static android.graphics.Path.FillType EVEN_ODD;
        public static android.graphics.Path.FillType WINDING;
    }
    public static class Op {
        public Op() {}
        public static android.graphics.Path.Op DIFFERENCE;
        public static android.graphics.Path.Op INTERSECT;
        public static android.graphics.Path.Op UNION;
        public static android.graphics.Path.Op XOR;
    }
}
