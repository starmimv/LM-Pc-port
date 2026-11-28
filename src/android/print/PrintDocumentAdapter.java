package android.print;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class PrintDocumentAdapter {
    public PrintDocumentAdapter() {}
    public void onFinish() {  }
    public static class LayoutResultCallback {
        public LayoutResultCallback() {}
        public void onLayoutCancelled() {  }
        public void onLayoutFailed(java.lang.CharSequence p0) {  }
        public void onLayoutFinished(android.print.PrintDocumentInfo p0, boolean p1) {  }
    }
    public static class WriteResultCallback {
        public WriteResultCallback() {}
        public void onWriteCancelled() {  }
        public void onWriteFailed(java.lang.CharSequence p0) {  }
        public void onWriteFinished(android.print.PageRange[] p0) {  }
    }
}
