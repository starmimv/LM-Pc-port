package android.text.method;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface KeyListener {
    default void clearMetaKeyState(android.view.View p0, android.text.Editable p1, int p2) {  }
    default int getInputType() { return 0; }
    default boolean onKeyDown(android.view.View p0, android.text.Editable p1, int p2, android.view.KeyEvent p3) { return false; }
    default boolean onKeyOther(android.view.View p0, android.text.Editable p1, android.view.KeyEvent p2) { return false; }
    default boolean onKeyUp(android.view.View p0, android.text.Editable p1, int p2, android.view.KeyEvent p3) { return false; }
}
