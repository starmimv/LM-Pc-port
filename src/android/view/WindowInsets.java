package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class WindowInsets {
    public WindowInsets() {}
    public static android.view.WindowInsets CONSUMED;
    public WindowInsets(android.view.WindowInsets p0) {}
    public android.view.WindowInsets consumeDisplayCutout() { return this; }
    public android.view.WindowInsets consumeStableInsets() { return this; }
    public android.view.WindowInsets consumeSystemWindowInsets() { return this; }
    public boolean equals(java.lang.Object p0) { return false; }
    public android.view.DisplayCutout getDisplayCutout() { return null; }
    public android.graphics.Insets getInsets(int p0) { return null; }
    public android.graphics.Insets getInsetsIgnoringVisibility(int p0) { return null; }
    public android.graphics.Insets getMandatorySystemGestureInsets() { return null; }
    public int getStableInsetBottom() { return 0; }
    public int getStableInsetLeft() { return 0; }
    public int getStableInsetRight() { return 0; }
    public int getStableInsetTop() { return 0; }
    public android.graphics.Insets getSystemGestureInsets() { return null; }
    public int getSystemWindowInsetBottom() { return 0; }
    public int getSystemWindowInsetLeft() { return 0; }
    public int getSystemWindowInsetRight() { return 0; }
    public int getSystemWindowInsetTop() { return 0; }
    public android.graphics.Insets getTappableElementInsets() { return null; }
    public int hashCode() { return 0; }
    public android.view.WindowInsets inset(int p0, int p1, int p2, int p3) { return this; }
    public boolean isConsumed() { return false; }
    public boolean isRound() { return false; }
    public boolean isVisible(int p0) { return false; }
    public android.view.WindowInsets replaceSystemWindowInsets(int p0, int p1, int p2, int p3) { return this; }
    public static class Builder {
        public Builder() {}
        public Builder(android.view.WindowInsets p0) {}
        public android.view.WindowInsets build() { return desktop.Env.newStub(android.view.WindowInsets.class); }
        public android.view.WindowInsets.Builder setDisplayCutout(android.view.DisplayCutout p0) { return this; }
        public android.view.WindowInsets.Builder setInsets(int p0, android.graphics.Insets p1) { return this; }
        public android.view.WindowInsets.Builder setInsetsIgnoringVisibility(int p0, android.graphics.Insets p1) { return this; }
        public android.view.WindowInsets.Builder setMandatorySystemGestureInsets(android.graphics.Insets p0) { return this; }
        public android.view.WindowInsets.Builder setStableInsets(android.graphics.Insets p0) { return this; }
        public android.view.WindowInsets.Builder setSystemGestureInsets(android.graphics.Insets p0) { return this; }
        public android.view.WindowInsets.Builder setSystemWindowInsets(android.graphics.Insets p0) { return this; }
        public android.view.WindowInsets.Builder setTappableElementInsets(android.graphics.Insets p0) { return this; }
        public android.view.WindowInsets.Builder setVisible(int p0, boolean p1) { return this; }
    }
    public static class Type {
        public Type() {}
        public static int captionBar() { return 0; }
        public static int displayCutout() { return 0; }
        public static int ime() { return 0; }
        public static int mandatorySystemGestures() { return 0; }
        public static int navigationBars() { return 0; }
        public static int statusBars() { return 0; }
        public static int systemGestures() { return 0; }
        public static int tappableElement() { return 0; }
    }
}
