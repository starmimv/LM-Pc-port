package javax.microedition.khronos.egl;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface EGL10 extends javax.microedition.khronos.egl.EGL {
    Object EGL_DEFAULT_DISPLAY = null;
    javax.microedition.khronos.egl.EGLContext EGL_NO_CONTEXT = null;
    javax.microedition.khronos.egl.EGLDisplay EGL_NO_DISPLAY = null;
    javax.microedition.khronos.egl.EGLSurface EGL_NO_SURFACE = null;
    default boolean eglChooseConfig(javax.microedition.khronos.egl.EGLDisplay p0, int[] p1, javax.microedition.khronos.egl.EGLConfig[] p2, int p3, int[] p4) { return false; }
    default javax.microedition.khronos.egl.EGLContext eglCreateContext(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLConfig p1, javax.microedition.khronos.egl.EGLContext p2, int[] p3) { return null; }
    default javax.microedition.khronos.egl.EGLSurface eglCreatePbufferSurface(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLConfig p1, int[] p2) { return null; }
    default javax.microedition.khronos.egl.EGLSurface eglCreateWindowSurface(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLConfig p1, java.lang.Object p2, int[] p3) { return null; }
    default boolean eglDestroyContext(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLContext p1) { return false; }
    default boolean eglDestroySurface(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLSurface p1) { return false; }
    default boolean eglGetConfigAttrib(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLConfig p1, int p2, int[] p3) { return false; }
    default javax.microedition.khronos.egl.EGLContext eglGetCurrentContext() { return null; }
    default javax.microedition.khronos.egl.EGLDisplay eglGetCurrentDisplay() { return null; }
    default javax.microedition.khronos.egl.EGLSurface eglGetCurrentSurface(int p0) { return null; }
    default javax.microedition.khronos.egl.EGLDisplay eglGetDisplay(java.lang.Object p0) { return null; }
    default int eglGetError() { return 0; }
    default boolean eglInitialize(javax.microedition.khronos.egl.EGLDisplay p0, int[] p1) { return false; }
    default boolean eglMakeCurrent(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLSurface p1, javax.microedition.khronos.egl.EGLSurface p2, javax.microedition.khronos.egl.EGLContext p3) { return false; }
    default boolean eglQuerySurface(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLSurface p1, int p2, int[] p3) { return false; }
    default boolean eglSwapBuffers(javax.microedition.khronos.egl.EGLDisplay p0, javax.microedition.khronos.egl.EGLSurface p1) { return false; }
    default boolean eglTerminate(javax.microedition.khronos.egl.EGLDisplay p0) { return false; }
}
