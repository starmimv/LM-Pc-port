package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface WindowInsetsController {
    default void addOnControllableInsetsChangedListener(android.view.WindowInsetsController.OnControllableInsetsChangedListener p0) {  }
    default void controlWindowInsetsAnimation(int p0, long p1, android.view.animation.Interpolator p2, android.os.CancellationSignal p3, android.view.WindowInsetsAnimationControlListener p4) {  }
    default int getSystemBarsAppearance() { return 0; }
    default int getSystemBarsBehavior() { return 0; }
    default void hide(int p0) {  }
    default void removeOnControllableInsetsChangedListener(android.view.WindowInsetsController.OnControllableInsetsChangedListener p0) {  }
    default void setSystemBarsAppearance(int p0, int p1) {  }
    default void setSystemBarsBehavior(int p0) {  }
    default void show(int p0) {  }
    public static interface OnControllableInsetsChangedListener {
    }
}
