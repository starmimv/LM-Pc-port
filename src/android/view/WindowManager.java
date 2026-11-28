package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface WindowManager {
    default void addView(android.view.View v, android.view.ViewGroup.LayoutParams p) {}
    default void removeView(android.view.View v) {}
    default void updateViewLayout(android.view.View v, android.view.ViewGroup.LayoutParams p) {}
    default android.view.Display getDefaultDisplay() { return new android.view.Display(); }
    public static class LayoutParams extends android.view.ViewGroup.LayoutParams {
        public LayoutParams() {}
        public int layoutInDisplayCutoutMode;
    }
}
