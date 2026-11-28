package android.webkit;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class WebView {
    public WebView() {}
    public WebView(android.content.Context p0) {}
    public void addJavascriptInterface(java.lang.Object p0, java.lang.String p1) {  }
    public boolean canScrollHorizontally(int p0) { return false; }
    public boolean canScrollVertically(int p0) { return false; }
    public void destroy() {  }
    public void evaluateJavascript(java.lang.String p0, android.webkit.ValueCallback p1) {  }
    public static java.lang.String findAddress(java.lang.String p0) { return null; }
    public android.content.Context getContext() { return null; }
    public android.os.Handler getHandler() { return null; }
    public int getHeight() { return 0; }
    public int getMeasuredHeight() { return 0; }
    public int getMeasuredWidth() { return 0; }
    public android.webkit.WebSettings getSettings() { return null; }
    public java.lang.String getTitle() { return null; }
    public android.view.ViewTreeObserver getViewTreeObserver() { return null; }
    public int getVisibility() { return 0; }
    public int getWidth() { return 0; }
    public float getX() { return 0; }
    public float getY() { return 0; }
    public boolean isAttachedToWindow() { return false; }
    public boolean isInEditMode() { return false; }
    public void loadData(java.lang.String p0, java.lang.String p1, java.lang.String p2) {  }
    public void loadDataWithBaseURL(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.lang.String p3, java.lang.String p4) {  }
    public void loadUrl(java.lang.String p0) {  }
    public void onAttachedToWindow() {  }
    public void onDetachedFromWindow() {  }
    public void onDraw(android.graphics.Canvas p0) {  }
    public boolean onGenericMotionEvent(android.view.MotionEvent p0) { return false; }
    public void onMeasure(int p0, int p1) {  }
    public void onPause() {  }
    public void onResume() {  }
    public boolean onTouchEvent(android.view.MotionEvent p0) { return false; }
    public boolean post(java.lang.Runnable p0) { return false; }
    public void removeJavascriptInterface(java.lang.String p0) {  }
    public void requestLayout() {  }
    public void setBackgroundColor(int p0) {  }
    public void setDownloadListener(android.webkit.DownloadListener p0) {  }
    public void setLayerType(int p0, android.graphics.Paint p1) {  }
    public void setLayoutParams(android.view.ViewGroup.LayoutParams p0) {  }
    public void setMeasuredDimension(int p0, int p1) {  }
    public void setOnClickListener(android.view.View.OnClickListener p0) {  }
    public void setOnTouchListener(android.view.View.OnTouchListener p0) {  }
    public void setVerticalScrollBarEnabled(boolean p0) {  }
    public void setVisibility(int p0) {  }
    public void setWebViewClient(android.webkit.WebViewClient p0) {  }
    public void stopLoading() {  }
    public boolean willNotDraw() { return false; }
    public static class WebViewTransport {
        public WebViewTransport() {}
        public void setWebView(android.webkit.WebView p0) {  }
    }
}
