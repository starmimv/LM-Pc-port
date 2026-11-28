package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface ViewParent {
    default android.view.ViewParent getParent() { return null; }
    default void notifySubtreeAccessibilityStateChanged(android.view.View p0, android.view.View p1, int p2) {  }
    default boolean onNestedFling(android.view.View p0, float p1, float p2, boolean p3) { return false; }
    default boolean onNestedPreFling(android.view.View p0, float p1, float p2) { return false; }
    default void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3) {  }
    default void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4) {  }
    default void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2) {  }
    default boolean onStartNestedScroll(android.view.View p0, android.view.View p1, int p2) { return false; }
    default void onStopNestedScroll(android.view.View p0) {  }
    default void requestDisallowInterceptTouchEvent(boolean p0) {  }
    default boolean requestSendAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) { return false; }
}
