package android.view;

import android.content.Context;
import android.graphics.Canvas;

public class View {
    public static final int VISIBLE = 0, INVISIBLE = 4, GONE = 8;
    protected Context mContext;
    protected View mParent;
    protected int mVisibility = VISIBLE, mBg;
    protected Object mTag;
    protected float mX, mY;
    public View() {}
    public View(Context c) { mContext = c; }
    public void bringToFront() {}
    public View findViewById(int id) { return this; }
    public Context getContext() { return mContext; }
    public int getWidth() { return desktop.Env.width; }
    public int getHeight() { return desktop.Env.height; }
    public static class MeasureSpec {
        public static final int UNSPECIFIED = 0, EXACTLY = 0x40000000, AT_MOST = 0x80000000;
        public MeasureSpec() {}
        public static int makeMeasureSpec(int size, int mode) { return (size & 0x3FFFFFFF) | mode; }
        public static int getMode(int spec) { return spec & 0xC0000000; }
        public static int getSize(int spec) { return spec & 0x3FFFFFFF; }
    }
    public static int getDefaultSize(int size, int spec) { int m = MeasureSpec.getMode(spec); return m == MeasureSpec.UNSPECIFIED ? size : MeasureSpec.getSize(spec); }
    public void setClickable(boolean b) {}
    public boolean dispatchTouchEvent(MotionEvent e) { return false; }
    public int getVisibility() { return mVisibility; }
    public volatile boolean dirty = true;
    protected boolean mWillNotDraw;
    private static final ViewTreeObserver OBSERVER = new ViewTreeObserver();
    public void invalidate() { dirty = true; }
    public void postInvalidate() { dirty = true; }
    public ViewTreeObserver getViewTreeObserver() { return OBSERVER; }
    public View findViewWithTag(Object t) { return t != null && t.equals(mTag) ? this : null; }
    public boolean willDraw() { return !mWillNotDraw; }
    public boolean isShown() { return mVisibility == VISIBLE && (mParent == null || mParent.isShown()); }
    public void onDraw(Canvas c) {}
    public boolean post(Runnable r) { desktop.Env.runOnUi(r); return true; }
    public void setBackgroundColor(int c) { mBg = c; }
    public void setFocusable(boolean b) {}
    public void setFocusableInTouchMode(boolean b) {}
    public void setKeepScreenOn(boolean b) {}
    public void setLayoutParams(ViewGroup.LayoutParams p) {}
    public void setSystemUiVisibility(int f) {}
    public void setTag(Object o) { mTag = o; }
    public Object getTag() { return mTag; }
    public void setVisibility(int v) { mVisibility = v; }
    public void setWillNotDraw(boolean b) { mWillNotDraw = b; }
    public void setX(float x) { mX = x; }
    public void setY(float y) { mY = y; }
    public boolean onTouchEvent(MotionEvent e) { return false; }
    public boolean onKeyDown(int k, KeyEvent e) { return false; }
    public boolean onKeyUp(int k, KeyEvent e) { return false; }
    public boolean requestFocus() { return true; }
    public void clearFocus() {}
    public static interface OnClickListener { void onClick(View v); }
    public static interface OnFocusChangeListener { void onFocusChange(View v, boolean b); }
    public static interface OnKeyListener { boolean onKey(View v, int k, KeyEvent e); }
    public static interface OnLongClickListener { boolean onLongClick(View v); }
    public static interface OnTouchListener { boolean onTouch(View v, MotionEvent e); }
    public static class AccessibilityDelegate { public AccessibilityDelegate() {} }
}
