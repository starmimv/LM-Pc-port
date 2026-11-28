package android.view;

import java.util.ArrayList;
import java.util.List;

public class ViewGroup extends View {
    private final List<View> kids = new ArrayList<>();
    public ViewGroup() { mWillNotDraw = true; }
    public ViewGroup(android.content.Context c) { super(c); mWillNotDraw = true; }
    public synchronized List<View> children() { return new ArrayList<>(kids); }
    public void addView(View v) { synchronized (this) { kids.add(v); v.mParent = this; } if (v instanceof android.opengl.GLSurfaceView) ((android.opengl.GLSurfaceView) v).attachedToWindow(); }
    public void addView(View v, int index, LayoutParams p) { addView(v); }
    public void addView(View v, LayoutParams p) { addView(v); }
    public synchronized void removeAllViews() { for (View v : kids) v.mParent = null; kids.clear(); }
    public synchronized void removeView(View v) { if (kids.remove(v)) v.mParent = null; }
    public View findViewWithTag(Object t) { View r = super.findViewWithTag(t); if (r != null) return r; for (View c : children()) { r = c.findViewWithTag(t); if (r != null) return r; } return null; }
    public static class MarginLayoutParams extends LayoutParams {
        public int leftMargin, topMargin, rightMargin, bottomMargin;
        public MarginLayoutParams() {}
        public MarginLayoutParams(int w, int h) { super(w, h); }
        public void setMargins(int l, int t, int r, int b) { leftMargin = l; topMargin = t; rightMargin = r; bottomMargin = b; }
    }
    public static class LayoutParams {
        public int width, height;
        public LayoutParams() {}
        public LayoutParams(int w, int h) { width = w; height = h; }
    }
}
