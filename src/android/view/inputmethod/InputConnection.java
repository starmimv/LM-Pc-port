package android.view.inputmethod;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface InputConnection {
    default boolean beginBatchEdit() { return false; }
    default boolean commitContent(android.view.inputmethod.InputContentInfo p0, int p1, android.os.Bundle p2) { return false; }
    default boolean endBatchEdit() { return false; }
    default boolean performPrivateCommand(java.lang.String p0, android.os.Bundle p1) { return false; }
}
