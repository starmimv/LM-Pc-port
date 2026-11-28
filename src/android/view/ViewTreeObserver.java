package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ViewTreeObserver {
    public ViewTreeObserver() {}
    public void addOnGlobalLayoutListener(android.view.ViewTreeObserver.OnGlobalLayoutListener p0) {  }
    public void addOnPreDrawListener(android.view.ViewTreeObserver.OnPreDrawListener p0) {  }
    public void addOnScrollChangedListener(android.view.ViewTreeObserver.OnScrollChangedListener p0) {  }
    public boolean isAlive() { return false; }
    public void removeGlobalOnLayoutListener(android.view.ViewTreeObserver.OnGlobalLayoutListener p0) {  }
    public void removeOnGlobalLayoutListener(android.view.ViewTreeObserver.OnGlobalLayoutListener p0) {  }
    public void removeOnPreDrawListener(android.view.ViewTreeObserver.OnPreDrawListener p0) {  }
    public void removeOnScrollChangedListener(android.view.ViewTreeObserver.OnScrollChangedListener p0) {  }
    public static interface OnGlobalLayoutListener {
        default void onGlobalLayout() {  }
    }
    public static interface OnPreDrawListener {
    }
    public static interface OnScrollChangedListener {
        default void onScrollChanged() {  }
    }
}
