package android.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;

public class Activity extends Context {
    private View content;
    private final Window window = new Window();
    private boolean finished;
    public Activity() {}
    public boolean dispatchTouchEvent(MotionEvent e) { return false; }
    public void finishAffinity() { finish(); }
    public boolean isFinishing() { return finished; }
    public void finish() { finished = true; desktop.Exit.arm(); new Thread(() -> { try { onPause(); onStop(); onDestroy(); } catch (Throwable t) {} System.exit(0); }).start(); }
    public Context getApplicationContext() { return this; }
    public Intent getIntent() { return new Intent(); }
    public String getLocalClassName() { return getClass().getSimpleName(); }
    public Window getWindow() { return window; }
    public WindowManager getWindowManager() { return new WindowManager() { }; }
    public void onActivityResult(int a, int b, Intent c) {}
    public void onCreate(Bundle b) {}
    public void onDestroy() {}
    public void onNewIntent(Intent i) {}
    public void onPause() {}
    public void onRestart() {}
    public void onResume() {}
    public void onStart() {}
    public void onStop() {}
    public void onWindowFocusChanged(boolean f) {}
    public boolean requestWindowFeature(int f) { return true; }
    public void runOnUiThread(Runnable r) { if (desktop.Env.isUi()) r.run(); else desktop.Env.runOnUi(r); }
    public void setContentView(View v) { content = v; desktop.Env.setContent(v); }
    public void setContentView(View v, ViewGroup.LayoutParams p) { setContentView(v); }
    public void setFinishOnTouchOutside(boolean b) {}
    public void setVolumeControlStream(int s) {}
    public void startActivity(Intent i) {}
    public void startActivityForResult(Intent i, int code) {}
    public void setResult(int r) {}
    public View findViewById(int id) { return null; }
    /** Ciclo de vida de arranque, invocado por desktop.Main en el hilo de UI. */
    public final void desktopLaunch() { onCreate(null); onStart(); onResume(); onWindowFocusChanged(true); }
}
