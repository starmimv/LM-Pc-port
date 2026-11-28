package android.graphics;
public class PointF {
    public float x, y;
    public PointF() {}
    public PointF(float x, float y) { this.x = x; this.y = y; }
    public PointF(Point p) { x = p.x; y = p.y; }
    public void set(float x, float y) { this.x = x; this.y = y; }
    public void offset(float dx, float dy) { x += dx; y += dy; }
    public final float length() { return (float) Math.sqrt(x * x + y * y); }
    public boolean equals(Object o) { return o instanceof PointF && ((PointF) o).x == x && ((PointF) o).y == y; }
    public int hashCode() { return Float.floatToIntBits(x) * 31 + Float.floatToIntBits(y); }
}
