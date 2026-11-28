package desktop;
/** GENERADO por gen_lwjgl.py: implementación de GL11 (ES 1.x) sobre LWJGL. */
public class GL11Impl implements javax.microedition.khronos.opengles.GL11 {
    @Override public void glActiveTexture(int p0) { desktop.GLX.glActiveTexture(p0); }
    @Override public void glBindBuffer(int p0, int p1) { desktop.GLX.glBindBuffer(p0, p1); }
    @Override public void glBindTexture(int p0, int p1) { desktop.GLX.glBindTexture(p0, p1); }
    @Override public void glBlendFunc(int p0, int p1) { desktop.GLX.glBlendFunc(p0, p1); }
    @Override public void glBufferData(int p0, int p1, java.nio.Buffer p2, int p3) { desktop.GLX.glBufferData(p0, p1, p2, p3); }
    @Override public void glClear(int p0) { desktop.GLX.glClear(p0); }
    @Override public void glClearColor(float p0, float p1, float p2, float p3) { desktop.GLX.glClearColor(p0, p1, p2, p3); }
    @Override public void glClearDepthf(float p0) { desktop.GLX.glClearDepthf(p0); }
    @Override public void glClientActiveTexture(int p0) { desktop.GLX.glClientActiveTexture(p0); }
    @Override public void glColor4f(float p0, float p1, float p2, float p3) { desktop.GLX.glColor4f(p0, p1, p2, p3); }
    @Override public void glColorMask(boolean p0, boolean p1, boolean p2, boolean p3) { desktop.GLX.glColorMask(p0, p1, p2, p3); }
    @Override public void glColorPointer(int p0, int p1, int p2, int p3) { desktop.GLX.glColorPointer(p0, p1, p2, p3); }
    @Override public void glColorPointer(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glColorPointer(p0, p1, p2, p3); }
    @Override public void glCopyTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { desktop.GLX.glCopyTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    @Override public void glCopyTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { desktop.GLX.glCopyTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    @Override public void glCullFace(int p0) { desktop.GLX.glCullFace(p0); }
    @Override public void glDeleteBuffers(int p0, int[] p1, int p2) { desktop.GLX.glDeleteBuffers(p0, p1, p2); }
    @Override public void glDeleteTextures(int p0, java.nio.IntBuffer p1) { desktop.GLX.glDeleteTextures(p0, p1); }
    @Override public void glDepthFunc(int p0) { desktop.GLX.glDepthFunc(p0); }
    @Override public void glDepthMask(boolean p0) { desktop.GLX.glDepthMask(p0); }
    @Override public void glDisable(int p0) { desktop.GLX.glDisable(p0); }
    @Override public void glDisableClientState(int p0) { desktop.GLX.glDisableClientState(p0); }
    @Override public void glDrawArrays(int p0, int p1, int p2) { desktop.GLX.glDrawArrays(p0, p1, p2); }
    @Override public void glDrawElements(int p0, int p1, int p2, int p3) { desktop.GLX.glDrawElements(p0, p1, p2, p3); }
    @Override public void glDrawElements(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glDrawElements(p0, p1, p2, p3); }
    @Override public void glEnable(int p0) { desktop.GLX.glEnable(p0); }
    @Override public void glEnableClientState(int p0) { desktop.GLX.glEnableClientState(p0); }
    @Override public void glFinish() { desktop.GLX.glFinish(); }
    @Override public void glFlush() { desktop.GLX.glFlush(); }
    @Override public void glFogf(int p0, float p1) { desktop.GLX.glFogf(p0, p1); }
    @Override public void glFogfv(int p0, java.nio.FloatBuffer p1) { desktop.GLX.glFogfv(p0, p1); }
    @Override public void glFogx(int p0, int p1) { desktop.GLX.glFogx(p0, p1); }
    @Override public void glFrustumf(float p0, float p1, float p2, float p3, float p4, float p5) { desktop.GLX.glFrustumf(p0, p1, p2, p3, p4, p5); }
    @Override public void glGenBuffers(int p0, int[] p1, int p2) { desktop.GLX.glGenBuffers(p0, p1, p2); }
    @Override public void glGenTextures(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGenTextures(p0, p1); }
    @Override public int glGetError() { return desktop.GLX.glGetError(); }
    @Override public void glGetIntegerv(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGetIntegerv(p0, p1); }
    @Override public java.lang.String glGetString(int p0) { return desktop.GLX.glGetString(p0); }
    @Override public void glLightModelfv(int p0, float[] p1, int p2) { desktop.GLX.glLightModelfv(p0, p1, p2); }
    @Override public void glLightf(int p0, int p1, float p2) { desktop.GLX.glLightf(p0, p1, p2); }
    @Override public void glLightfv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glLightfv(p0, p1, p2, p3); }
    @Override public void glLineWidth(float p0) { desktop.GLX.glLineWidth(p0); }
    @Override public void glLoadIdentity() { desktop.GLX.glLoadIdentity(); }
    @Override public void glLoadMatrixf(float[] p0, int p1) { desktop.GLX.glLoadMatrixf(p0, p1); }
    @Override public void glMaterialf(int p0, int p1, float p2) { desktop.GLX.glMaterialf(p0, p1, p2); }
    @Override public void glMaterialfv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glMaterialfv(p0, p1, p2, p3); }
    @Override public void glMatrixMode(int p0) { desktop.GLX.glMatrixMode(p0); }
    @Override public void glMultMatrixf(float[] p0, int p1) { desktop.GLX.glMultMatrixf(p0, p1); }
    @Override public void glNormalPointer(int p0, int p1, int p2) { desktop.GLX.glNormalPointer(p0, p1, p2); }
    @Override public void glNormalPointer(int p0, int p1, java.nio.Buffer p2) { desktop.GLX.glNormalPointer(p0, p1, p2); }
    @Override public void glPointSize(float p0) { desktop.GLX.glPointSize(p0); }
    @Override public void glPopMatrix() { desktop.GLX.glPopMatrix(); }
    @Override public void glPushMatrix() { desktop.GLX.glPushMatrix(); }
    @Override public void glReadPixels(int p0, int p1, int p2, int p3, int p4, int p5, java.nio.Buffer p6) { desktop.GLX.glReadPixels(p0, p1, p2, p3, p4, p5, p6); }
    @Override public void glScalef(float p0, float p1, float p2) { desktop.GLX.glScalef(p0, p1, p2); }
    @Override public void glScissor(int p0, int p1, int p2, int p3) { desktop.GLX.glScissor(p0, p1, p2, p3); }
    @Override public void glShadeModel(int p0) { desktop.GLX.glShadeModel(p0); }
    @Override public void glTexCoordPointer(int p0, int p1, int p2, int p3) { desktop.GLX.glTexCoordPointer(p0, p1, p2, p3); }
    @Override public void glTexCoordPointer(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glTexCoordPointer(p0, p1, p2, p3); }
    @Override public void glTexEnvx(int p0, int p1, int p2) { desktop.GLX.glTexEnvx(p0, p1, p2); }
    @Override public void glTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { desktop.GLX.glTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7, p8); }
    @Override public void glTexParameterf(int p0, int p1, float p2) { desktop.GLX.glTexParameterf(p0, p1, p2); }
    @Override public void glTexParameterx(int p0, int p1, int p2) { desktop.GLX.glTexParameterx(p0, p1, p2); }
    @Override public void glTranslatef(float p0, float p1, float p2) { desktop.GLX.glTranslatef(p0, p1, p2); }
    @Override public void glVertexPointer(int p0, int p1, int p2, int p3) { desktop.GLX.glVertexPointer(p0, p1, p2, p3); }
    @Override public void glVertexPointer(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glVertexPointer(p0, p1, p2, p3); }
    @Override public void glViewport(int p0, int p1, int p2, int p3) { desktop.GLX.glViewport(p0, p1, p2, p3); }
}
