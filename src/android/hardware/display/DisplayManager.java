package android.hardware.display;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class DisplayManager {
    public DisplayManager() {}
    public android.view.Display getDisplay(int p0) { return null; }
    public android.view.Display[] getDisplays() { return null; }
    public android.view.Display[] getDisplays(java.lang.String p0) { return null; }
    public void registerDisplayListener(android.hardware.display.DisplayManager.DisplayListener p0, android.os.Handler p1) {  }
    public void unregisterDisplayListener(android.hardware.display.DisplayManager.DisplayListener p0) {  }
    public static interface DisplayListener {
        void onDisplayAdded(int i);
        void onDisplayChanged(int i);
        void onDisplayRemoved(int i);
    }
}
