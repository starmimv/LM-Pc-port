package android.view;
public class KeyEvent {
    public static final int ACTION_DOWN = 0, ACTION_UP = 1;
    public static final int KEYCODE_BACK = 4, KEYCODE_MENU = 82, KEYCODE_VOLUME_UP = 24, KEYCODE_VOLUME_DOWN = 25, KEYCODE_ENTER = 66;
    private int action, code, repeat, source = 0x101;
    public KeyEvent() {}
    public KeyEvent(int action, int code) { this.action = action; this.code = code; }
    public KeyEvent(int action, int code, int source) { this(action, code); this.source = source; }
    public int getAction() { return action; }
    public int getKeyCode() { return code; }
    public int getRepeatCount() { return repeat; }
    public int getSource() { return source; }
    public static class DispatcherState { public DispatcherState() {} }
}
