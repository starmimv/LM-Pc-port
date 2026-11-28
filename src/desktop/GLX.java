package desktop;

import org.lwjgl.opengl.*;

/** GENERADO por gen_lwjgl.py: GLES2/GL10/GL11 de Android sobre LWJGL 3 (OpenGL de escritorio, perfil de compatibilidad). */
public final class GLX {
    public static void glActiveTexture(int p0) { GL13.glActiveTexture(p0); }
    public static void glAttachShader(int p0, int p1) { GL20.glAttachShader(p0, p1); }
    public static void glBindBuffer(int p0, int p1) { GL15.glBindBuffer(p0, p1); }
    /** Framebuffer de la pantalla virtual: si el juego pide bindear el 0 ("la pantalla"), se le da este. */
    public static volatile int screenFbo = 0;
    public static void glBindFramebuffer(int p0, int p1) { GL30.glBindFramebuffer(p0, p1 == 0 ? screenFbo : p1); }
    public static void glBindRenderbuffer(int p0, int p1) { GL30.glBindRenderbuffer(p0, p1); }
    public static void glBindTexture(int p0, int p1) { GL11.glBindTexture(p0, p1); }
    public static void glBlendFunc(int p0, int p1) { GL11.glBlendFunc(p0, p1); }
    public static void glBufferData(int p0, int p1, java.nio.Buffer p2, int p3) { GL15.nglBufferData(p0, p1, desktop.LwjglBackend.addr(p2), p3); }
    public static void glBufferSubData(int p0, int p1, int p2, java.nio.Buffer p3) { GL15.nglBufferSubData(p0, p1, p2, desktop.LwjglBackend.addr(p3)); }
    public static int glCheckFramebufferStatus(int p0) { return GL30.glCheckFramebufferStatus(p0); }
    public static void glClear(int p0) { GL11.glClear(p0); }
    public static void glClearColor(float p0, float p1, float p2, float p3) { GL11.glClearColor(p0, p1, p2, p3); }
    public static void glClearDepthf(float p0) { GL11.glClearDepth(p0); }
    public static void glClearStencil(int p0) { GL11.glClearStencil(p0); }
    public static void glClientActiveTexture(int p0) { GL13.glClientActiveTexture(p0); }
    public static void glColor4f(float p0, float p1, float p2, float p3) { GL11.glColor4f(p0, p1, p2, p3); }
    public static void glColorMask(boolean p0, boolean p1, boolean p2, boolean p3) { GL11.glColorMask(p0, p1, p2, p3); }
    public static void glColorPointer(int p0, int p1, int p2, int p3) { GL11.glColorPointer(p0, p1, p2, (long) p3); }
    public static void glColorPointer(int p0, int p1, int p2, java.nio.Buffer p3) { GL11.nglColorPointer(p0, p1, p2, desktop.LwjglBackend.addr(p3)); }
    public static void glCompileShader(int p0) {
        GL20.glCompileShader(p0);
        if (GL20.glGetShaderi(p0, GL20.GL_COMPILE_STATUS) == 0) {
            String src = GL20.glGetShaderSource(p0, 8192);
            System.err.println("[gl] ERROR compilando shader " + p0 + ":\n" + GL20.glGetShaderInfoLog(p0) + "\n--- fuente ---\n" + src);
        }
    }
    public static void glCompressedTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, java.nio.Buffer p7) { GL13.nglCompressedTexImage2D(p0, p1, p2, p3, p4, p5, p6, desktop.LwjglBackend.addr(p7)); }
    public static void glCompressedTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { GL13.nglCompressedTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7, desktop.LwjglBackend.addr(p8)); }
    public static void glCopyTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { GL11.glCopyTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    public static void glCopyTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { GL11.glCopyTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    public static int glCreateProgram() { return GL20.glCreateProgram(); }
    public static int glCreateShader(int p0) { return GL20.glCreateShader(p0); }
    public static void glCullFace(int p0) { GL11.glCullFace(p0); }
    public static void glDeleteBuffers(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) GL15.glDeleteBuffers(p1[p2 + i]); }
    public static void glDeleteBuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) GL15.glDeleteBuffers(p1.get(p1.position() + i)); }
    public static void glDeleteFramebuffers(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) GL30.glDeleteFramebuffers(p1[p2 + i]); }
    public static void glDeleteFramebuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) GL30.glDeleteFramebuffers(p1.get(p1.position() + i)); }
    public static void glDeleteProgram(int p0) { GL20.glDeleteProgram(p0); }
    public static void glDeleteRenderbuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) GL30.glDeleteRenderbuffers(p1.get(p1.position() + i)); }
    public static void glDeleteShader(int p0) { GL20.glDeleteShader(p0); }
    public static void glDeleteTextures(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) GL11.glDeleteTextures(p1[p2 + i]); }
    public static void glDeleteTextures(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) GL11.glDeleteTextures(p1.get(p1.position() + i)); }
    public static void glDepthFunc(int p0) { GL11.glDepthFunc(p0); }
    public static void glDepthMask(boolean p0) { GL11.glDepthMask(p0); }
    public static void glDepthRangef(float p0, float p1) { GL11.glDepthRange(p0, p1); }
    public static void glDisable(int p0) { GL11.glDisable(p0); }
    public static void glDisableClientState(int p0) { GL11.glDisableClientState(p0); }
    public static void glDisableVertexAttribArray(int p0) { GL20.glDisableVertexAttribArray(p0); }
    public static void glDrawArrays(int p0, int p1, int p2) { GL11.glDrawArrays(p0, p1, p2); }
    public static void glDrawElements(int p0, int p1, int p2, int p3) { GL11.glDrawElements(p0, p1, p2, (long) p3); }
    public static void glDrawElements(int p0, int p1, int p2, java.nio.Buffer p3) { GL11.nglDrawElements(p0, p1, p2, desktop.LwjglBackend.addr(p3)); }
    public static void glEnable(int p0) { GL11.glEnable(p0); }
    public static void glEnableClientState(int p0) { GL11.glEnableClientState(p0); }
    public static void glEnableVertexAttribArray(int p0) { GL20.glEnableVertexAttribArray(p0); }
    public static void glFinish() { GL11.glFinish(); }
    public static void glFlush() { GL11.glFlush(); }
    public static void glFogf(int p0, float p1) { GL11.glFogf(p0, p1); }
    public static void glFogfv(int p0, java.nio.FloatBuffer p1) { GL11.glFogfv(p0, p1); }
    public static void glFogx(int p0, int p1) { GL11.glFogi(p0, p1); }
    public static void glFramebufferRenderbuffer(int p0, int p1, int p2, int p3) { GL30.glFramebufferRenderbuffer(p0, p1, p2, p3); }
    public static void glFramebufferTexture2D(int p0, int p1, int p2, int p3, int p4) { GL30.glFramebufferTexture2D(p0, p1, p2, p3, p4); }
    public static void glFrontFace(int p0) { GL11.glFrontFace(p0); }
    public static void glFrustumf(float p0, float p1, float p2, float p3, float p4, float p5) { GL11.glFrustum(p0, p1, p2, p3, p4, p5); }
    public static void glGenBuffers(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) p1[p2 + i] = GL15.glGenBuffers(); }
    public static void glGenBuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) p1.put(p1.position() + i, GL15.glGenBuffers()); }
    public static void glGenFramebuffers(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) p1[p2 + i] = GL30.glGenFramebuffers(); }
    public static void glGenFramebuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) p1.put(p1.position() + i, GL30.glGenFramebuffers()); }
    public static void glGenRenderbuffers(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) p1.put(p1.position() + i, GL30.glGenRenderbuffers()); }
    public static void glGenTextures(int p0, int[] p1, int p2) { for (int i = 0; i < p0; i++) p1[p2 + i] = GL11.glGenTextures(); }
    public static void glGenTextures(int p0, java.nio.IntBuffer p1) { for (int i = 0; i < p0; i++) p1.put(p1.position() + i, GL11.glGenTextures()); }
    public static int glGetAttribLocation(int p0, java.lang.String p1) { return GL20.glGetAttribLocation(p0, p1); }
    public static void glGetBooleanv(int p0, boolean[] p1, int p2) { int[] t = new int[16]; GL11.glGetIntegerv(p0, t); p1[p2] = t[0] != 0; }
    public static void glGetBooleanv(int p0, java.nio.IntBuffer p1) { int[] t = new int[16]; GL11.glGetIntegerv(p0, t); for (int i = 0; i < Math.min(16, p1.remaining()); i++) p1.put(p1.position() + i, t[i]); }
    public static void glGetBufferParameteriv(int p0, int p1, int[] p2, int p3) { p2[p3] = GL15.glGetBufferParameteri(p0, p1); }
    public static void glGetBufferParameteriv(int p0, int p1, java.nio.IntBuffer p2) { p2.put(p2.position(), GL15.glGetBufferParameteri(p0, p1)); }
    public static int glGetError() { return GL11.glGetError(); }
    public static void glGetFloatv(int p0, float[] p1, int p2) { float[] t = new float[16]; GL11.glGetFloatv(p0, t); for (int i = 0; i < Math.min(16, p1.length - p2); i++) p1[p2 + i] = t[i]; }
    public static void glGetFloatv(int p0, java.nio.FloatBuffer p1) { float[] t = new float[16]; GL11.glGetFloatv(p0, t); for (int i = 0; i < Math.min(16, p1.remaining()); i++) p1.put(p1.position() + i, t[i]); }
    public static void glGetIntegerv(int p0, int[] p1, int p2) { int[] t = new int[16]; GL11.glGetIntegerv(p0, t); for (int i = 0; i < Math.min(16, p1.length - p2); i++) p1[p2 + i] = t[i]; }
    public static void glGetIntegerv(int p0, java.nio.IntBuffer p1) { int[] t = new int[16]; GL11.glGetIntegerv(p0, t); for (int i = 0; i < Math.min(16, p1.remaining()); i++) p1.put(p1.position() + i, t[i]); }
    public static java.lang.String glGetProgramInfoLog(int p0) { return GL20.glGetProgramInfoLog(p0); }
    public static void glGetProgramiv(int p0, int p1, int[] p2, int p3) { p2[p3] = GL20.glGetProgrami(p0, p1); }
    public static java.lang.String glGetShaderInfoLog(int p0) { return GL20.glGetShaderInfoLog(p0); }
    public static void glGetShaderiv(int p0, int p1, int[] p2, int p3) { p2[p3] = GL20.glGetShaderi(p0, p1); }
    public static java.lang.String glGetString(int p0) { return GL11.glGetString(p0); }
    public static int glGetUniformLocation(int p0, java.lang.String p1) { return GL20.glGetUniformLocation(p0, p1); }
    public static void glHint(int p0, int p1) { GL11.glHint(p0, p1); }
    public static boolean glIsBuffer(int p0) { return GL15.glIsBuffer(p0); }
    public static boolean glIsEnabled(int p0) { return GL11.glIsEnabled(p0); }
    public static boolean glIsTexture(int p0) { return GL11.glIsTexture(p0); }
    public static void glLightModelfv(int p0, float[] p1, int p2) { GL11.glLightModelfv(p0, java.util.Arrays.copyOfRange(p1, p2, p2 + 4)); }
    public static void glLightf(int p0, int p1, float p2) { GL11.glLightf(p0, p1, p2); }
    public static void glLightfv(int p0, int p1, float[] p2, int p3) { GL11.glLightfv(p0, p1, java.util.Arrays.copyOfRange(p2, p3, p3 + 4)); }
    public static void glLineWidth(float p0) { GL11.glLineWidth(p0); }
    public static void glLinkProgram(int p0) {
        GL20.glLinkProgram(p0);
        if (GL20.glGetProgrami(p0, GL20.GL_LINK_STATUS) == 0) System.err.println("[gl] ERROR enlazando programa " + p0 + ":\n" + GL20.glGetProgramInfoLog(p0));
    }
    public static void glLoadIdentity() { GL11.glLoadIdentity(); }
    public static void glLoadMatrixf(float[] p0, int p1) { GL11.glLoadMatrixf(java.util.Arrays.copyOfRange(p0, p1, p1 + 16)); }
    public static void glMaterialf(int p0, int p1, float p2) { GL11.glMaterialf(p0, p1, p2); }
    public static void glMaterialfv(int p0, int p1, float[] p2, int p3) { GL11.glMaterialfv(p0, p1, java.util.Arrays.copyOfRange(p2, p3, p3 + 4)); }
    public static void glMatrixMode(int p0) { GL11.glMatrixMode(p0); }
    public static void glMultMatrixf(float[] p0, int p1) { GL11.glMultMatrixf(java.util.Arrays.copyOfRange(p0, p1, p1 + 16)); }
    public static void glNormalPointer(int p0, int p1, int p2) { GL11.glNormalPointer(p0, p1, (long) p2); }
    public static void glNormalPointer(int p0, int p1, java.nio.Buffer p2) { GL11.nglNormalPointer(p0, p1, desktop.LwjglBackend.addr(p2)); }
    public static void glPixelStorei(int p0, int p1) { GL11.glPixelStorei(p0, p1); }
    public static void glPointSize(float p0) { GL11.glPointSize(p0); }
    public static void glPolygonOffset(float p0, float p1) { GL11.glPolygonOffset(p0, p1); }
    public static void glPopMatrix() { GL11.glPopMatrix(); }
    public static void glPushMatrix() { GL11.glPushMatrix(); }
    public static void glReadPixels(int p0, int p1, int p2, int p3, int p4, int p5, java.nio.Buffer p6) { GL11.nglReadPixels(p0, p1, p2, p3, p4, p5, desktop.LwjglBackend.addr(p6)); }
    public static void glRenderbufferStorage(int p0, int p1, int p2, int p3) { GL30.glRenderbufferStorage(p0, p1, p2, p3); }
    public static void glSampleCoverage(float p0, boolean p1) { GL13.glSampleCoverage(p0, p1); }
    public static void glScalef(float p0, float p1, float p2) { GL11.glScalef(p0, p1, p2); }
    public static void glScissor(int p0, int p1, int p2, int p3) { GL11.glScissor(p0, p1, p2, p3); }
    public static void glShadeModel(int p0) { GL11.glShadeModel(p0); }
    public static void glShaderSource(int p0, java.lang.String p1) { GL20.glShaderSource(p0, desktop.LwjglBackend.fixShader(p1)); }
    public static void glStencilFunc(int p0, int p1, int p2) { GL11.glStencilFunc(p0, p1, p2); }
    public static void glStencilMask(int p0) { GL11.glStencilMask(p0); }
    public static void glStencilOp(int p0, int p1, int p2) { GL11.glStencilOp(p0, p1, p2); }
    public static void glTexCoordPointer(int p0, int p1, int p2, int p3) { GL11.glTexCoordPointer(p0, p1, p2, (long) p3); }
    public static void glTexCoordPointer(int p0, int p1, int p2, java.nio.Buffer p3) { GL11.nglTexCoordPointer(p0, p1, p2, desktop.LwjglBackend.addr(p3)); }
    public static void glTexEnvx(int p0, int p1, int p2) { GL11.glTexEnvi(p0, p1, p2); }
    public static void glTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { GL11.nglTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7, desktop.LwjglBackend.addr(p8)); }
    public static void glTexParameterf(int p0, int p1, float p2) { GL11.glTexParameterf(p0, p1, p2); }
    public static void glTexParameterfv(int p0, int p1, float[] p2, int p3) { GL11.glTexParameterfv(p0, p1, java.util.Arrays.copyOfRange(p2, p3, p2.length)); }
    public static void glTexParameterfv(int p0, int p1, java.nio.FloatBuffer p2) { GL11.glTexParameterfv(p0, p1, p2); }
    public static void glTexParameteri(int p0, int p1, int p2) { GL11.glTexParameteri(p0, p1, p2); }
    public static void glTexParameteriv(int p0, int p1, int[] p2, int p3) { GL11.glTexParameteriv(p0, p1, java.util.Arrays.copyOfRange(p2, p3, p2.length)); }
    public static void glTexParameteriv(int p0, int p1, java.nio.IntBuffer p2) { GL11.glTexParameteriv(p0, p1, p2); }
    public static void glTexParameterx(int p0, int p1, int p2) { GL11.glTexParameteri(p0, p1, p2); }
    public static void glTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { GL11.nglTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7, desktop.LwjglBackend.addr(p8)); }
    public static void glTranslatef(float p0, float p1, float p2) { GL11.glTranslatef(p0, p1, p2); }
    public static void glUniform1f(int p0, float p1) { GL20.glUniform1f(p0, p1); }
    public static void glUniform1fv(int p0, int p1, float[] p2, int p3) { GL20.glUniform1fv(p0, java.util.Arrays.copyOfRange(p2, p3, p3 + p1 * 1)); }
    public static void glUniform1i(int p0, int p1) { GL20.glUniform1i(p0, p1); }
    public static void glUniform1iv(int p0, int p1, int[] p2, int p3) { GL20.glUniform1iv(p0, java.util.Arrays.copyOfRange(p2, p3, p3 + p1 * 1)); }
    public static void glUniform2f(int p0, float p1, float p2) { GL20.glUniform2f(p0, p1, p2); }
    public static void glUniform3f(int p0, float p1, float p2, float p3) { GL20.glUniform3f(p0, p1, p2, p3); }
    public static void glUniform3fv(int p0, int p1, float[] p2, int p3) { GL20.glUniform3fv(p0, java.util.Arrays.copyOfRange(p2, p3, p3 + p1 * 3)); }
    public static void glUniform4f(int p0, float p1, float p2, float p3, float p4) { GL20.glUniform4f(p0, p1, p2, p3, p4); }
    public static void glUniform4fv(int p0, int p1, float[] p2, int p3) { GL20.glUniform4fv(p0, java.util.Arrays.copyOfRange(p2, p3, p3 + p1 * 4)); }
    public static void glUniformMatrix3fv(int p0, int p1, boolean p2, float[] p3, int p4) { GL20.glUniformMatrix3fv(p0, p2, java.util.Arrays.copyOfRange(p3, p4, p4 + 9 * p1)); }
    public static void glUniformMatrix4fv(int p0, int p1, boolean p2, float[] p3, int p4) { GL20.glUniformMatrix4fv(p0, p2, java.util.Arrays.copyOfRange(p3, p4, p4 + 16 * p1)); }
    public static void glUniformMatrix4fv(int p0, int p1, boolean p2, java.nio.FloatBuffer p3) { GL20.glUniformMatrix4fv(p0, p2, p3); }
    public static void glUseProgram(int p0) { GL20.glUseProgram(p0); }
    public static void glValidateProgram(int p0) { GL20.glValidateProgram(p0); }
    public static void glVertexAttribPointer(int p0, int p1, int p2, boolean p3, int p4, int p5) { GL20.glVertexAttribPointer(p0, p1, p2, p3, p4, (long) p5); }
    public static void glVertexAttribPointer(int p0, int p1, int p2, boolean p3, int p4, java.nio.Buffer p5) { GL20.nglVertexAttribPointer(p0, p1, p2, p3, p4, desktop.LwjglBackend.addr(p5)); }
    public static void glVertexPointer(int p0, int p1, int p2, int p3) { GL11.glVertexPointer(p0, p1, p2, (long) p3); }
    public static void glVertexPointer(int p0, int p1, int p2, java.nio.Buffer p3) { GL11.nglVertexPointer(p0, p1, p2, desktop.LwjglBackend.addr(p3)); }
    public static void glViewport(int p0, int p1, int p2, int p3) { GL11.glViewport(p0, p1, p2, p3); }
}
