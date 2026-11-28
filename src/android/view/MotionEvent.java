package android.view;
public class MotionEvent {
    public static final int ACTION_DOWN = 0, ACTION_UP = 1, ACTION_MOVE = 2, ACTION_CANCEL = 3, ACTION_POINTER_DOWN = 5, ACTION_POINTER_UP = 6, ACTION_MASK = 0xff, ACTION_POINTER_INDEX_MASK = 0xff00, ACTION_POINTER_INDEX_SHIFT = 8;
    private int action; private float[] xs = {0}, ys = {0};
    public MotionEvent() {}
    public static MotionEvent obtain(int action, float x, float y) { MotionEvent e = new MotionEvent(); e.action = action; e.xs = new float[]{x}; e.ys = new float[]{y}; return e; }
    public int getAction() { return action; }
    public int getActionIndex() { return (action & ACTION_POINTER_INDEX_MASK) >> ACTION_POINTER_INDEX_SHIFT; }
    public int getActionMasked() { return action & ACTION_MASK; }
    public int getPointerCount() { return xs.length; }
    public float getX() { return xs[0]; }
    public float getX(int i) { return xs[i]; }
    public float getY() { return ys[0]; }
    public float getY(int i) { return ys[i]; }
    public int getPointerId(int i) { return i; }
    public long getEventTime() { return System.currentTimeMillis(); }
}
