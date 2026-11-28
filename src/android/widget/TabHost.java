package android.widget;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class TabHost {
    public TabHost() {}
    public TabHost(android.content.Context p0, android.util.AttributeSet p1) {}
    public void addTab(android.widget.TabHost.TabSpec p0) {  }
    public void addView(android.view.View p0, android.view.ViewGroup.LayoutParams p1) {  }
    public android.view.View findViewById(int p0) { return null; }
    public java.lang.String getCurrentTabTag() { return null; }
    public int getId() { return 0; }
    public void onAttachedToWindow() {  }
    public void onDetachedFromWindow() {  }
    public void onRestoreInstanceState(android.os.Parcelable p0) {  }
    public android.os.Parcelable onSaveInstanceState() { return null; }
    public void setCurrentTabByTag(java.lang.String p0) {  }
    public void setId(int p0) {  }
    public void setOnTabChangedListener(android.widget.TabHost.OnTabChangeListener p0) {  }
    public void setup() {  }
    public static interface OnTabChangeListener {
        default void onTabChanged(java.lang.String p0) {  }
    }
    public static interface TabContentFactory {
    }
    public static class TabSpec {
        public TabSpec() {}
        public java.lang.String getTag() { return null; }
        public android.widget.TabHost.TabSpec setContent(android.widget.TabHost.TabContentFactory p0) { return this; }
    }
}
