package android.graphics;

/** Matriz afin 3x3 (igual disposicion que Android: MSCALE_X, MSKEW_X, MTRANS_X, MSKEW_Y, MSCALE_Y, MTRANS_Y, 0, 0, 1). */
public class Matrix {
    public float[] v = { 1, 0, 0, 0, 1, 0, 0, 0, 1 };
    public float sx = 1, sy = 1;            // compat: escala (se mantiene sincronizada)
    public Matrix() {}
    public Matrix(Matrix o) { if (o != null) set(o); }
    private void sync() { sx = v[0]; sy = v[4]; }
    public void reset() { v = new float[]{ 1, 0, 0, 0, 1, 0, 0, 0, 1 }; sync(); }
    public void set(Matrix o) { v = o.v.clone(); sync(); }
    public void setValues(float[] a) { System.arraycopy(a, 0, v, 0, 9); sync(); }
    public void getValues(float[] a) { System.arraycopy(v, 0, a, 0, 9); }
    private static float[] mul(float[] a, float[] b) {
        float[] r = new float[9];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { float s = 0; for (int k = 0; k < 3; k++) s += a[i * 3 + k] * b[k * 3 + j]; r[i * 3 + j] = s; }
        return r;
    }
    private boolean pre(float[] m) { v = mul(v, m); sync(); return true; }
    private boolean post(float[] m) { v = mul(m, v); sync(); return true; }
    private static float[] sc(float x, float y) { return new float[]{ x, 0, 0, 0, y, 0, 0, 0, 1 }; }
    private static float[] tr(float x, float y) { return new float[]{ 1, 0, x, 0, 1, y, 0, 0, 1 }; }
    private static float[] rot(float deg) { double r = Math.toRadians(deg); float c = (float) Math.cos(r), s = (float) Math.sin(r); return new float[]{ c, -s, 0, s, c, 0, 0, 0, 1 }; }
    public boolean preScale(float x, float y) { return pre(sc(x, y)); }
    public boolean postScale(float x, float y) { return post(sc(x, y)); }
    public boolean preTranslate(float x, float y) { return pre(tr(x, y)); }
    public boolean postTranslate(float x, float y) { return post(tr(x, y)); }
    public boolean preRotate(float d) { return pre(rot(d)); }
    public boolean postRotate(float d) { return post(rot(d)); }
    public boolean preConcat(Matrix o) { return pre(o.v); }
    public boolean postConcat(Matrix o) { return post(o.v); }
    public void setScale(float x, float y) { v = sc(x, y); sync(); }
    public void setTranslate(float x, float y) { v = tr(x, y); sync(); }
    public void setRotate(float d) { v = rot(d); sync(); }
    public void mapPoints(float[] dst, float[] src) {
        int n = Math.min(dst.length, src.length) / 2;
        for (int i = 0; i < n; i++) { float x = src[2 * i], y = src[2 * i + 1]; dst[2 * i] = v[0] * x + v[1] * y + v[2]; dst[2 * i + 1] = v[3] * x + v[4] * y + v[5]; }
    }
    public void mapPoints(float[] p) { mapPoints(p, p.clone()); }
    public java.awt.geom.AffineTransform toAffine() { return new java.awt.geom.AffineTransform(v[0], v[3], v[1], v[4], v[2], v[5]); }
}
