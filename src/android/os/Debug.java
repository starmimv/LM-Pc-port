package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Debug {
    public Debug() {}
    public static void getMemoryInfo(android.os.Debug.MemoryInfo p0) {  }
    public static boolean isDebuggerConnected() { return false; }
    public static boolean waitingForDebugger() { return false; }
    public static class MemoryInfo {
        public MemoryInfo() {}
        public int dalvikPrivateDirty;
        public int dalvikPss;
        public int dalvikSharedDirty;
        public int nativePrivateDirty;
        public int nativePss;
        public int nativeSharedDirty;
        public int otherPrivateDirty;
        public int otherPss;
        public int otherSharedDirty;
    }
}
