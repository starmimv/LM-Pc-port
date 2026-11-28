package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class PowerManager {
    public PowerManager() {}
    public boolean isInteractive() { return false; }
    public boolean isPowerSaveMode() { return false; }
    public boolean isScreenOn() { return false; }
    public android.os.PowerManager.WakeLock newWakeLock(int p0, java.lang.String p1) { return null; }
    public static class WakeLock {
        public WakeLock() {}
        public void acquire() {  }
        public void acquire(long p0) {  }
        public boolean isHeld() { return false; }
        public void release() {  }
        public void setReferenceCounted(boolean p0) {  }
        public void setWorkSource(android.os.WorkSource p0) {  }
    }
}
