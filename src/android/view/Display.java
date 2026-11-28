package android.view;
public class Display {
    public Display() {}
    public DisplayCutout getCutout() { return null; }
    public void getMetrics(android.util.DisplayMetrics m) { m.density = desktop.Env.density; m.widthPixels = desktop.Env.width; m.heightPixels = desktop.Env.height; }
    public void getRealMetrics(android.util.DisplayMetrics m) { getMetrics(m); }
    public int getRotation() { return 1; }
    public int getWidth() { return desktop.Env.width; }
    public int getHeight() { return desktop.Env.height; }
}
