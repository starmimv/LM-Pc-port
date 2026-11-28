package android.opengl;
/** GENERADO por gen_lwjgl.py */
public class GLES20 {
    public GLES20() {}
    public static void glActiveTexture(int p0) { desktop.GLX.glActiveTexture(p0); }
    public static void glAttachShader(int p0, int p1) { desktop.GLX.glAttachShader(p0, p1); }
    public static void glBindBuffer(int p0, int p1) { desktop.GLX.glBindBuffer(p0, p1); }
    public static void glBindFramebuffer(int p0, int p1) { desktop.GLX.glBindFramebuffer(p0, p1); }
    public static void glBindRenderbuffer(int p0, int p1) { desktop.GLX.glBindRenderbuffer(p0, p1); }
    public static void glBindTexture(int p0, int p1) { desktop.GLX.glBindTexture(p0, p1); }
    public static void glBlendFunc(int p0, int p1) { desktop.GLX.glBlendFunc(p0, p1); }
    public static void glBufferData(int p0, int p1, java.nio.Buffer p2, int p3) { desktop.GLX.glBufferData(p0, p1, p2, p3); }
    public static void glBufferSubData(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glBufferSubData(p0, p1, p2, p3); }
    public static int glCheckFramebufferStatus(int p0) { return desktop.GLX.glCheckFramebufferStatus(p0); }
    public static void glClear(int p0) { desktop.GLX.glClear(p0); }
    public static void glClearColor(float p0, float p1, float p2, float p3) { desktop.GLX.glClearColor(p0, p1, p2, p3); }
    public static void glClearDepthf(float p0) { desktop.GLX.glClearDepthf(p0); }
    public static void glClearStencil(int p0) { desktop.GLX.glClearStencil(p0); }
    public static void glColorMask(boolean p0, boolean p1, boolean p2, boolean p3) { desktop.GLX.glColorMask(p0, p1, p2, p3); }
    public static void glCompileShader(int p0) { desktop.GLX.glCompileShader(p0); }
    public static void glCompressedTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, java.nio.Buffer p7) { desktop.GLX.glCompressedTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    public static void glCompressedTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { desktop.GLX.glCompressedTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7, p8); }
    public static void glCopyTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { desktop.GLX.glCopyTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    public static void glCopyTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) { desktop.GLX.glCopyTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7); }
    public static int glCreateProgram() { return desktop.GLX.glCreateProgram(); }
    public static int glCreateShader(int p0) { return desktop.GLX.glCreateShader(p0); }
    public static void glCullFace(int p0) { desktop.GLX.glCullFace(p0); }
    public static void glDeleteBuffers(int p0, int[] p1, int p2) { desktop.GLX.glDeleteBuffers(p0, p1, p2); }
    public static void glDeleteBuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glDeleteBuffers(p0, p1); }
    public static void glDeleteFramebuffers(int p0, int[] p1, int p2) { desktop.GLX.glDeleteFramebuffers(p0, p1, p2); }
    public static void glDeleteFramebuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glDeleteFramebuffers(p0, p1); }
    public static void glDeleteProgram(int p0) { desktop.GLX.glDeleteProgram(p0); }
    public static void glDeleteRenderbuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glDeleteRenderbuffers(p0, p1); }
    public static void glDeleteShader(int p0) { desktop.GLX.glDeleteShader(p0); }
    public static void glDeleteTextures(int p0, int[] p1, int p2) { desktop.GLX.glDeleteTextures(p0, p1, p2); }
    public static void glDeleteTextures(int p0, java.nio.IntBuffer p1) { desktop.GLX.glDeleteTextures(p0, p1); }
    public static void glDepthFunc(int p0) { desktop.GLX.glDepthFunc(p0); }
    public static void glDepthMask(boolean p0) { desktop.GLX.glDepthMask(p0); }
    public static void glDepthRangef(float p0, float p1) { desktop.GLX.glDepthRangef(p0, p1); }
    public static void glDisable(int p0) { desktop.GLX.glDisable(p0); }
    public static void glDisableVertexAttribArray(int p0) { desktop.GLX.glDisableVertexAttribArray(p0); }
    public static void glDrawArrays(int p0, int p1, int p2) { desktop.GLX.glDrawArrays(p0, p1, p2); }
    public static void glDrawElements(int p0, int p1, int p2, int p3) { desktop.GLX.glDrawElements(p0, p1, p2, p3); }
    public static void glDrawElements(int p0, int p1, int p2, java.nio.Buffer p3) { desktop.GLX.glDrawElements(p0, p1, p2, p3); }
    public static void glEnable(int p0) { desktop.GLX.glEnable(p0); }
    public static void glEnableVertexAttribArray(int p0) { desktop.GLX.glEnableVertexAttribArray(p0); }
    public static void glFinish() { desktop.GLX.glFinish(); }
    public static void glFlush() { desktop.GLX.glFlush(); }
    public static void glFramebufferRenderbuffer(int p0, int p1, int p2, int p3) { desktop.GLX.glFramebufferRenderbuffer(p0, p1, p2, p3); }
    public static void glFramebufferTexture2D(int p0, int p1, int p2, int p3, int p4) { desktop.GLX.glFramebufferTexture2D(p0, p1, p2, p3, p4); }
    public static void glFrontFace(int p0) { desktop.GLX.glFrontFace(p0); }
    public static void glGenBuffers(int p0, int[] p1, int p2) { desktop.GLX.glGenBuffers(p0, p1, p2); }
    public static void glGenBuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGenBuffers(p0, p1); }
    public static void glGenFramebuffers(int p0, int[] p1, int p2) { desktop.GLX.glGenFramebuffers(p0, p1, p2); }
    public static void glGenFramebuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGenFramebuffers(p0, p1); }
    public static void glGenRenderbuffers(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGenRenderbuffers(p0, p1); }
    public static void glGenTextures(int p0, int[] p1, int p2) { desktop.GLX.glGenTextures(p0, p1, p2); }
    public static void glGenTextures(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGenTextures(p0, p1); }
    public static int glGetAttribLocation(int p0, java.lang.String p1) { return desktop.GLX.glGetAttribLocation(p0, p1); }
    public static void glGetBooleanv(int p0, boolean[] p1, int p2) { desktop.GLX.glGetBooleanv(p0, p1, p2); }
    public static void glGetBooleanv(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGetBooleanv(p0, p1); }
    public static void glGetBufferParameteriv(int p0, int p1, int[] p2, int p3) { desktop.GLX.glGetBufferParameteriv(p0, p1, p2, p3); }
    public static void glGetBufferParameteriv(int p0, int p1, java.nio.IntBuffer p2) { desktop.GLX.glGetBufferParameteriv(p0, p1, p2); }
    public static int glGetError() { return desktop.GLX.glGetError(); }
    public static void glGetFloatv(int p0, float[] p1, int p2) { desktop.GLX.glGetFloatv(p0, p1, p2); }
    public static void glGetFloatv(int p0, java.nio.FloatBuffer p1) { desktop.GLX.glGetFloatv(p0, p1); }
    public static void glGetIntegerv(int p0, int[] p1, int p2) { desktop.GLX.glGetIntegerv(p0, p1, p2); }
    public static void glGetIntegerv(int p0, java.nio.IntBuffer p1) { desktop.GLX.glGetIntegerv(p0, p1); }
    public static java.lang.String glGetProgramInfoLog(int p0) { return desktop.GLX.glGetProgramInfoLog(p0); }
    public static void glGetProgramiv(int p0, int p1, int[] p2, int p3) { desktop.GLX.glGetProgramiv(p0, p1, p2, p3); }
    public static java.lang.String glGetShaderInfoLog(int p0) { return desktop.GLX.glGetShaderInfoLog(p0); }
    public static void glGetShaderiv(int p0, int p1, int[] p2, int p3) { desktop.GLX.glGetShaderiv(p0, p1, p2, p3); }
    public static java.lang.String glGetString(int p0) { return desktop.GLX.glGetString(p0); }
    public static int glGetUniformLocation(int p0, java.lang.String p1) { return desktop.GLX.glGetUniformLocation(p0, p1); }
    public static void glHint(int p0, int p1) { desktop.GLX.glHint(p0, p1); }
    public static boolean glIsBuffer(int p0) { return desktop.GLX.glIsBuffer(p0); }
    public static boolean glIsEnabled(int p0) { return desktop.GLX.glIsEnabled(p0); }
    public static boolean glIsTexture(int p0) { return desktop.GLX.glIsTexture(p0); }
    public static void glLineWidth(float p0) { desktop.GLX.glLineWidth(p0); }
    public static void glLinkProgram(int p0) { desktop.GLX.glLinkProgram(p0); }
    public static void glPixelStorei(int p0, int p1) { desktop.GLX.glPixelStorei(p0, p1); }
    public static void glPolygonOffset(float p0, float p1) { desktop.GLX.glPolygonOffset(p0, p1); }
    public static void glReadPixels(int p0, int p1, int p2, int p3, int p4, int p5, java.nio.Buffer p6) { desktop.GLX.glReadPixels(p0, p1, p2, p3, p4, p5, p6); }
    public static void glRenderbufferStorage(int p0, int p1, int p2, int p3) { desktop.GLX.glRenderbufferStorage(p0, p1, p2, p3); }
    public static void glSampleCoverage(float p0, boolean p1) { desktop.GLX.glSampleCoverage(p0, p1); }
    public static void glScissor(int p0, int p1, int p2, int p3) { desktop.GLX.glScissor(p0, p1, p2, p3); }
    public static void glShaderSource(int p0, java.lang.String p1) { desktop.GLX.glShaderSource(p0, p1); }
    public static void glStencilFunc(int p0, int p1, int p2) { desktop.GLX.glStencilFunc(p0, p1, p2); }
    public static void glStencilMask(int p0) { desktop.GLX.glStencilMask(p0); }
    public static void glStencilOp(int p0, int p1, int p2) { desktop.GLX.glStencilOp(p0, p1, p2); }
    public static void glTexImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { desktop.GLX.glTexImage2D(p0, p1, p2, p3, p4, p5, p6, p7, p8); }
    public static void glTexParameterf(int p0, int p1, float p2) { desktop.GLX.glTexParameterf(p0, p1, p2); }
    public static void glTexParameterfv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glTexParameterfv(p0, p1, p2, p3); }
    public static void glTexParameterfv(int p0, int p1, java.nio.FloatBuffer p2) { desktop.GLX.glTexParameterfv(p0, p1, p2); }
    public static void glTexParameteri(int p0, int p1, int p2) { desktop.GLX.glTexParameteri(p0, p1, p2); }
    public static void glTexParameteriv(int p0, int p1, int[] p2, int p3) { desktop.GLX.glTexParameteriv(p0, p1, p2, p3); }
    public static void glTexParameteriv(int p0, int p1, java.nio.IntBuffer p2) { desktop.GLX.glTexParameteriv(p0, p1, p2); }
    public static void glTexSubImage2D(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, java.nio.Buffer p8) { desktop.GLX.glTexSubImage2D(p0, p1, p2, p3, p4, p5, p6, p7, p8); }
    public static void glUniform1f(int p0, float p1) { desktop.GLX.glUniform1f(p0, p1); }
    public static void glUniform1fv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glUniform1fv(p0, p1, p2, p3); }
    public static void glUniform1i(int p0, int p1) { desktop.GLX.glUniform1i(p0, p1); }
    public static void glUniform1iv(int p0, int p1, int[] p2, int p3) { desktop.GLX.glUniform1iv(p0, p1, p2, p3); }
    public static void glUniform2f(int p0, float p1, float p2) { desktop.GLX.glUniform2f(p0, p1, p2); }
    public static void glUniform3f(int p0, float p1, float p2, float p3) { desktop.GLX.glUniform3f(p0, p1, p2, p3); }
    public static void glUniform3fv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glUniform3fv(p0, p1, p2, p3); }
    public static void glUniform4f(int p0, float p1, float p2, float p3, float p4) { desktop.GLX.glUniform4f(p0, p1, p2, p3, p4); }
    public static void glUniform4fv(int p0, int p1, float[] p2, int p3) { desktop.GLX.glUniform4fv(p0, p1, p2, p3); }
    public static void glUniformMatrix3fv(int p0, int p1, boolean p2, float[] p3, int p4) { desktop.GLX.glUniformMatrix3fv(p0, p1, p2, p3, p4); }
    public static void glUniformMatrix4fv(int p0, int p1, boolean p2, float[] p3, int p4) { desktop.GLX.glUniformMatrix4fv(p0, p1, p2, p3, p4); }
    public static void glUniformMatrix4fv(int p0, int p1, boolean p2, java.nio.FloatBuffer p3) { desktop.GLX.glUniformMatrix4fv(p0, p1, p2, p3); }
    public static void glUseProgram(int p0) { desktop.GLX.glUseProgram(p0); }
    public static void glValidateProgram(int p0) { desktop.GLX.glValidateProgram(p0); }
    public static void glVertexAttribPointer(int p0, int p1, int p2, boolean p3, int p4, int p5) { desktop.GLX.glVertexAttribPointer(p0, p1, p2, p3, p4, p5); }
    public static void glVertexAttribPointer(int p0, int p1, int p2, boolean p3, int p4, java.nio.Buffer p5) { desktop.GLX.glVertexAttribPointer(p0, p1, p2, p3, p4, p5); }
    public static void glViewport(int p0, int p1, int p2, int p3) { desktop.GLX.glViewport(p0, p1, p2, p3); }
}
