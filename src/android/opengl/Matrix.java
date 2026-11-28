package android.opengl;

/** Implementacion real de android.opengl.Matrix (column-major, igual que Android). */
public class Matrix {
    public Matrix() {}
    public static void multiplyMM(float[] r, int ro, float[] l, int lo, float[] rh, int rho) {
        float[] t = new float[16];
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) {
            float s = 0; for (int k = 0; k < 4; k++) s += l[lo + k * 4 + j] * rh[rho + i * 4 + k];
            t[i * 4 + j] = s;
        }
        System.arraycopy(t, 0, r, ro, 16);
    }
    public static void multiplyMV(float[] r, int ro, float[] m, int mo, float[] v, int vo) {
        float x = v[vo], y = v[vo + 1], z = v[vo + 2], w = v[vo + 3];
        r[ro] = m[mo] * x + m[mo + 4] * y + m[mo + 8] * z + m[mo + 12] * w;
        r[ro + 1] = m[mo + 1] * x + m[mo + 5] * y + m[mo + 9] * z + m[mo + 13] * w;
        r[ro + 2] = m[mo + 2] * x + m[mo + 6] * y + m[mo + 10] * z + m[mo + 14] * w;
        r[ro + 3] = m[mo + 3] * x + m[mo + 7] * y + m[mo + 11] * z + m[mo + 15] * w;
    }
    public static void transposeM(float[] r, int ro, float[] m, int mo) {
        float[] t = new float[16];
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) t[j * 4 + i] = m[mo + i * 4 + j];
        System.arraycopy(t, 0, r, ro, 16);
    }
    public static boolean invertM(float[] o, int oo, float[] m, int mo) {
        double[][] a = new double[4][8];
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) a[i][j] = m[mo + j * 4 + i];
        for (int i = 0; i < 4; i++) a[i][4 + i] = 1;
        for (int c = 0; c < 4; c++) {
            int p = c; for (int r = c + 1; r < 4; r++) if (Math.abs(a[r][c]) > Math.abs(a[p][c])) p = r;
            if (Math.abs(a[p][c]) < 1e-12) return false;
            double[] tmp = a[c]; a[c] = a[p]; a[p] = tmp;
            double d = a[c][c]; for (int j = 0; j < 8; j++) a[c][j] /= d;
            for (int r = 0; r < 4; r++) if (r != c) { double f = a[r][c]; for (int j = 0; j < 8; j++) a[r][j] -= f * a[c][j]; }
        }
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) o[oo + j * 4 + i] = (float) a[i][4 + j];
        return true;
    }
    public static void orthoM(float[] m, int o, float l, float r, float b, float t, float n, float f) {
        float rw = 1f / (r - l), rh = 1f / (t - b), rd = 1f / (f - n);
        for (int i = 0; i < 16; i++) m[o + i] = 0;
        m[o] = 2f * rw; m[o + 5] = 2f * rh; m[o + 10] = -2f * rd;
        m[o + 12] = -(r + l) * rw; m[o + 13] = -(t + b) * rh; m[o + 14] = -(f + n) * rd; m[o + 15] = 1f;
    }
    public static void frustumM(float[] m, int o, float l, float r, float b, float t, float n, float f) {
        float rw = 1f / (r - l), rh = 1f / (t - b), rd = 1f / (n - f);
        for (int i = 0; i < 16; i++) m[o + i] = 0;
        m[o] = 2f * n * rw; m[o + 5] = 2f * n * rh; m[o + 8] = (r + l) * rw; m[o + 9] = (t + b) * rh;
        m[o + 10] = (f + n) * rd; m[o + 11] = -1f; m[o + 14] = 2f * f * n * rd;
    }
    public static void perspectiveM(float[] m, int o, float fovy, float aspect, float zn, float zf) {
        float f = 1f / (float) Math.tan(fovy * (Math.PI / 360.0)), rd = 1f / (zn - zf);
        for (int i = 0; i < 16; i++) m[o + i] = 0;
        m[o] = f / aspect; m[o + 5] = f; m[o + 10] = (zf + zn) * rd; m[o + 11] = -1f; m[o + 14] = 2f * zf * zn * rd;
    }
    public static void setIdentityM(float[] m, int o) { for (int i = 0; i < 16; i++) m[o + i] = 0; for (int i = 0; i < 16; i += 5) m[o + i] = 1; }
    public static void scaleM(float[] d, int dof, float[] s, int sof, float x, float y, float z) {
        for (int i = 0; i < 4; i++) { d[dof + i] = s[sof + i] * x; d[dof + 4 + i] = s[sof + 4 + i] * y; d[dof + 8 + i] = s[sof + 8 + i] * z; d[dof + 12 + i] = s[sof + 12 + i]; }
    }
    public static void scaleM(float[] m, int o, float x, float y, float z) {
        for (int i = 0; i < 4; i++) { m[o + i] *= x; m[o + 4 + i] *= y; m[o + 8 + i] *= z; }
    }
    public static void translateM(float[] d, int dof, float[] s, int sof, float x, float y, float z) {
        if (d != s || dof != sof) System.arraycopy(s, sof, d, dof, 12);
        for (int i = 0; i < 4; i++) d[dof + 12 + i] = s[sof + i] * x + s[sof + 4 + i] * y + s[sof + 8 + i] * z + s[sof + 12 + i];
    }
    public static void translateM(float[] m, int o, float x, float y, float z) {
        for (int i = 0; i < 4; i++) m[o + 12 + i] += m[o + i] * x + m[o + 4 + i] * y + m[o + 8 + i] * z;
    }
    public static void setRotateM(float[] m, int o, float a, float x, float y, float z) {
        m[o + 3] = 0; m[o + 7] = 0; m[o + 11] = 0; m[o + 12] = 0; m[o + 13] = 0; m[o + 14] = 0; m[o + 15] = 1;
        a *= (float) (Math.PI / 180.0);
        float s = (float) Math.sin(a), c = (float) Math.cos(a);
        float len = (float) Math.sqrt(x * x + y * y + z * z);
        if (len != 0) { x /= len; y /= len; z /= len; }
        float nc = 1 - c, xy = x * y, yz = y * z, zx = z * x, xs = x * s, ys = y * s, zs = z * s;
        m[o] = x * x * nc + c; m[o + 4] = xy * nc - zs; m[o + 8] = zx * nc + ys;
        m[o + 1] = xy * nc + zs; m[o + 5] = y * y * nc + c; m[o + 9] = yz * nc - xs;
        m[o + 2] = zx * nc - ys; m[o + 6] = yz * nc + xs; m[o + 10] = z * z * nc + c;
    }
    public static void rotateM(float[] d, int dof, float[] s, int sof, float a, float x, float y, float z) {
        float[] r = new float[16]; setRotateM(r, 0, a, x, y, z); multiplyMM(d, dof, s, sof, r, 0);
    }
    public static void rotateM(float[] m, int o, float a, float x, float y, float z) {
        float[] t = new float[16]; rotateM(t, 0, m, o, a, x, y, z); System.arraycopy(t, 0, m, o, 16);
    }
    public static void setLookAtM(float[] m, int o, float ex, float ey, float ez, float cx, float cy, float cz, float ux, float uy, float uz) {
        float fx = cx - ex, fy = cy - ey, fz = cz - ez;
        float rl = 1f / (float) Math.sqrt(fx * fx + fy * fy + fz * fz); fx *= rl; fy *= rl; fz *= rl;
        float sx = fy * uz - fz * uy, sy = fz * ux - fx * uz, sz = fx * uy - fy * ux;
        float sl = 1f / (float) Math.sqrt(sx * sx + sy * sy + sz * sz); sx *= sl; sy *= sl; sz *= sl;
        float vx = sy * fz - sz * fy, vy = sz * fx - sx * fz, vz = sx * fy - sy * fx;
        m[o] = sx; m[o + 1] = vx; m[o + 2] = -fx; m[o + 3] = 0; m[o + 4] = sy; m[o + 5] = vy; m[o + 6] = -fy; m[o + 7] = 0;
        m[o + 8] = sz; m[o + 9] = vz; m[o + 10] = -fz; m[o + 11] = 0; m[o + 12] = 0; m[o + 13] = 0; m[o + 14] = 0; m[o + 15] = 1;
        translateM(m, o, -ex, -ey, -ez);
    }
    public static float length(float x, float y, float z) { return (float) Math.sqrt(x * x + y * y + z * z); }
}
