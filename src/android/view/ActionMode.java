package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ActionMode {
    public ActionMode() {}
    public static interface Callback {
        default boolean onActionItemClicked(android.view.ActionMode p0, android.view.MenuItem p1) { return false; }
        default boolean onCreateActionMode(android.view.ActionMode p0, android.view.Menu p1) { return false; }
        default void onDestroyActionMode(android.view.ActionMode p0) {  }
        default boolean onPrepareActionMode(android.view.ActionMode p0, android.view.Menu p1) { return false; }
    }
}
