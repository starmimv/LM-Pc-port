package android.view.animation;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Animation {
    public Animation() {}
    public void cancel() {  }
    public boolean hasEnded() { return false; }
    public boolean hasStarted() { return false; }
    public void reset() {  }
    public void setAnimationListener(android.view.animation.Animation.AnimationListener p0) {  }
    public void setDuration(long p0) {  }
    public void setInterpolator(android.view.animation.Interpolator p0) {  }
    public void start() {  }
    public static interface AnimationListener {
        default void onAnimationEnd(android.view.animation.Animation p0) {  }
        default void onAnimationStart(android.view.animation.Animation p0) {  }
    }
}
