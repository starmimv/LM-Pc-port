package android.opengl;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class EGL14 {
    public EGL14() {}
    public static android.opengl.EGLContext EGL_NO_CONTEXT;
    public static android.opengl.EGLDisplay EGL_NO_DISPLAY;
    public static android.opengl.EGLSurface EGL_NO_SURFACE;
    public static boolean eglChooseConfig(android.opengl.EGLDisplay p0, int[] p1, int p2, android.opengl.EGLConfig[] p3, int p4, int p5, int[] p6, int p7) { return false; }
    public static android.opengl.EGLContext eglCreateContext(android.opengl.EGLDisplay p0, android.opengl.EGLConfig p1, android.opengl.EGLContext p2, int[] p3, int p4) { return null; }
    public static android.opengl.EGLSurface eglCreatePbufferSurface(android.opengl.EGLDisplay p0, android.opengl.EGLConfig p1, int[] p2, int p3) { return null; }
    public static android.opengl.EGLSurface eglCreateWindowSurface(android.opengl.EGLDisplay p0, android.opengl.EGLConfig p1, java.lang.Object p2, int[] p3, int p4) { return null; }
    public static boolean eglDestroyContext(android.opengl.EGLDisplay p0, android.opengl.EGLContext p1) { return false; }
    public static boolean eglDestroySurface(android.opengl.EGLDisplay p0, android.opengl.EGLSurface p1) { return false; }
    public static android.opengl.EGLDisplay eglGetDisplay(int p0) { return null; }
    public static int eglGetError() { return 0; }
    public static boolean eglInitialize(android.opengl.EGLDisplay p0, int[] p1, int p2, int[] p3, int p4) { return false; }
    public static boolean eglMakeCurrent(android.opengl.EGLDisplay p0, android.opengl.EGLSurface p1, android.opengl.EGLSurface p2, android.opengl.EGLContext p3) { return false; }
    public static java.lang.String eglQueryString(android.opengl.EGLDisplay p0, int p1) { return null; }
    public static boolean eglQuerySurface(android.opengl.EGLDisplay p0, android.opengl.EGLSurface p1, int p2, int[] p3, int p4) { return false; }
    public static boolean eglReleaseThread() { return false; }
    public static boolean eglSwapBuffers(android.opengl.EGLDisplay p0, android.opengl.EGLSurface p1) { return false; }
    public static boolean eglTerminate(android.opengl.EGLDisplay p0) { return false; }
}
