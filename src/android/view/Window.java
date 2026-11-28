package android.view;
public class Window {
    private final View decor = new View();
    private final WindowManager.LayoutParams attrs = new WindowManager.LayoutParams();
    public Window() {}
    public void addFlags(int f) {}
    public void setFlags(int f, int m) {}
    public void setBackgroundDrawableResource(int r) {}
    public WindowManager.LayoutParams getAttributes() { return attrs; }
    public void setAttributes(WindowManager.LayoutParams a) {}
    public View getDecorView() { return decor; }
    public WindowInsetsController getInsetsController() { return new WindowInsetsController() { }; }
    public void setDecorFitsSystemWindows(boolean b) {}
}
