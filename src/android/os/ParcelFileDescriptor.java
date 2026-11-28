package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ParcelFileDescriptor {
    public ParcelFileDescriptor() {}
    public static android.os.Parcelable.Creator CREATOR;
    public void close() {  }
    public static android.os.ParcelFileDescriptor[] createPipe() { return null; }
    public int detachFd() { return 0; }
    public static android.os.ParcelFileDescriptor fromDatagramSocket(java.net.DatagramSocket p0) { return null; }
    public int getFd() { return 0; }
    public java.io.FileDescriptor getFileDescriptor() { return null; }
    public static android.os.ParcelFileDescriptor open(java.io.File p0, int p1) { return null; }
    public static class AutoCloseInputStream {
        public AutoCloseInputStream() {}
        public AutoCloseInputStream(android.os.ParcelFileDescriptor p0) {}
    }
    public static class AutoCloseOutputStream {
        public AutoCloseOutputStream() {}
        public AutoCloseOutputStream(android.os.ParcelFileDescriptor p0) {}
    }
}
