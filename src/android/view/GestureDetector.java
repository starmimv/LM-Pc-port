package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class GestureDetector {
    public GestureDetector() {}
    public GestureDetector(android.content.Context p0, android.view.GestureDetector.OnGestureListener p1) {}
    public GestureDetector(android.content.Context p0, android.view.GestureDetector.OnGestureListener p1, android.os.Handler p2) {}
    public boolean isLongpressEnabled() { return false; }
    public boolean onTouchEvent(android.view.MotionEvent p0) { return false; }
    public void setIsLongpressEnabled(boolean p0) {  }
    public void setOnDoubleTapListener(android.view.GestureDetector.OnDoubleTapListener p0) {  }
    public static interface OnDoubleTapListener {
        default boolean onDoubleTap(android.view.MotionEvent p0) { return false; }
        default boolean onDoubleTapEvent(android.view.MotionEvent p0) { return false; }
        default boolean onSingleTapConfirmed(android.view.MotionEvent p0) { return false; }
    }
    public static interface OnGestureListener {
        default boolean onDown(android.view.MotionEvent p0) { return false; }
        default boolean onFling(android.view.MotionEvent p0, android.view.MotionEvent p1, float p2, float p3) { return false; }
        default void onLongPress(android.view.MotionEvent p0) {  }
        default boolean onScroll(android.view.MotionEvent p0, android.view.MotionEvent p1, float p2, float p3) { return false; }
        default void onShowPress(android.view.MotionEvent p0) {  }
        default boolean onSingleTapUp(android.view.MotionEvent p0) { return false; }
    }
}
