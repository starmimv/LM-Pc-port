package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class MediaCodec {
    public MediaCodec() {}
    public void configure(android.media.MediaFormat p0, android.view.Surface p1, android.media.MediaCrypto p2, int p3) {  }
    public static android.media.MediaCodec createByCodecName(java.lang.String p0) { return null; }
    public android.view.Surface createInputSurface() { return null; }
    public int dequeueInputBuffer(long p0) { return 0; }
    public int dequeueOutputBuffer(android.media.MediaCodec.BufferInfo p0, long p1) { return 0; }
    public void flush() {  }
    public android.media.MediaCodecInfo getCodecInfo() { return null; }
    public java.nio.ByteBuffer getInputBuffer(int p0) { return null; }
    public java.nio.ByteBuffer[] getInputBuffers() { return null; }
    public android.media.MediaFormat getInputFormat() { return null; }
    public java.nio.ByteBuffer getOutputBuffer(int p0) { return null; }
    public java.nio.ByteBuffer[] getOutputBuffers() { return null; }
    public android.media.MediaFormat getOutputFormat() { return null; }
    public android.media.MediaFormat getOutputFormat(int p0) { return null; }
    public void queueInputBuffer(int p0, int p1, int p2, long p3, int p4) {  }
    public void queueSecureInputBuffer(int p0, int p1, android.media.MediaCodec.CryptoInfo p2, long p3, int p4) {  }
    public void release() {  }
    public void releaseOutputBuffer(int p0, long p1) {  }
    public void releaseOutputBuffer(int p0, boolean p1) {  }
    public void setCallback(android.media.MediaCodec.Callback p0, android.os.Handler p1) {  }
    public void setOutputSurface(android.view.Surface p0) {  }
    public void setParameters(android.os.Bundle p0) {  }
    public void setVideoScalingMode(int p0) {  }
    public void start() {  }
    public void stop() {  }
    public static class BufferInfo {
        public BufferInfo() {}
        public int flags;
        public int offset;
        public long presentationTimeUs;
        public int size;
        public void set(int p0, int p1, long p2, int p3) {  }
    }
    public static class Callback {
        public Callback() {}
    }
    public static class CodecException extends java.lang.RuntimeException {
        public CodecException() {}
        public java.lang.String getDiagnosticInfo() { return null; }
        public boolean isRecoverable() { return false; }
    }
    public static class CryptoException extends java.lang.RuntimeException {
        public CryptoException() {}
        public int getErrorCode() { return 0; }
    }
    public static class CryptoInfo {
        public CryptoInfo() {}
        public byte[] iv;
        public byte[] key;
        public int mode;
        public int[] numBytesOfClearData;
        public int[] numBytesOfEncryptedData;
        public int numSubSamples;
        public void setPattern(android.media.MediaCodec.CryptoInfo.Pattern p0) {  }
        public static class Pattern {
            public Pattern() {}
            public Pattern(int p0, int p1) {}
            public void set(int p0, int p1) {  }
        }
    }
}
