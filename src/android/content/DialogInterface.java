package android.content;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface DialogInterface {
    default void dismiss() {  }
    public static interface OnCancelListener {
        default void onCancel(android.content.DialogInterface p0) {  }
    }
    public static interface OnClickListener {
        void onClick(android.content.DialogInterface d, int w);
    }
    public static interface OnDismissListener {
    }
    public static interface OnKeyListener {
        default boolean onKey(android.content.DialogInterface p0, int p1, android.view.KeyEvent p2) { return false; }
    }
    public static interface OnMultiChoiceClickListener {
        default void onClick(android.content.DialogInterface p0, int p1, boolean p2) {  }
    }
    public static interface OnShowListener {
    }
}
