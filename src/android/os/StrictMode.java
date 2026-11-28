package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class StrictMode {
    public StrictMode() {}
    public static android.os.StrictMode.ThreadPolicy allowThreadDiskReads() { return null; }
    public static android.os.StrictMode.ThreadPolicy allowThreadDiskWrites() { return null; }
    public static android.os.StrictMode.ThreadPolicy getThreadPolicy() { return null; }
    public static android.os.StrictMode.VmPolicy getVmPolicy() { return null; }
    public static void setThreadPolicy(android.os.StrictMode.ThreadPolicy p0) {  }
    public static void setVmPolicy(android.os.StrictMode.VmPolicy p0) {  }
    public static class ThreadPolicy {
        public ThreadPolicy() {}
        public static class Builder {
            public Builder() {}
            public Builder(android.os.StrictMode.ThreadPolicy p0) {}
            public android.os.StrictMode.ThreadPolicy build() { return desktop.Env.newStub(android.os.StrictMode.ThreadPolicy.class); }
            public android.os.StrictMode.ThreadPolicy.Builder detectAll() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder detectNetwork() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder detectResourceMismatches() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder detectUnbufferedIo() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder penaltyLog() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder permitDiskReads() { return this; }
            public android.os.StrictMode.ThreadPolicy.Builder permitDiskWrites() { return this; }
        }
    }
    public static class VmPolicy {
        public VmPolicy() {}
        public static class Builder {
            public Builder() {}
            public Builder(android.os.StrictMode.VmPolicy p0) {}
            public android.os.StrictMode.VmPolicy build() { return desktop.Env.newStub(android.os.StrictMode.VmPolicy.class); }
            public android.os.StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch() { return this; }
        }
    }
}
