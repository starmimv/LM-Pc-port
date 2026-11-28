package android.view.accessibility;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class AccessibilityManager {
    public AccessibilityManager() {}
    public boolean addAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener p0) { return false; }
    public boolean addTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener p0) { return false; }
    public java.util.List getEnabledAccessibilityServiceList(int p0) { return null; }
    public java.util.List getInstalledAccessibilityServiceList() { return null; }
    public boolean isEnabled() { return false; }
    public boolean isTouchExplorationEnabled() { return false; }
    public boolean removeAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener p0) { return false; }
    public boolean removeTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener p0) { return false; }
    public void sendAccessibilityEvent(android.view.accessibility.AccessibilityEvent p0) {  }
    public static interface AccessibilityStateChangeListener {
    }
    public static interface TouchExplorationStateChangeListener {
    }
}
