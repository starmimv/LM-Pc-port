package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface Menu {
    default android.view.MenuItem add(int p0) { return null; }
    default android.view.MenuItem add(int p0, int p1, int p2, int p3) { return null; }
    default android.view.MenuItem add(int p0, int p1, int p2, java.lang.CharSequence p3) { return null; }
    default android.view.MenuItem add(java.lang.CharSequence p0) { return null; }
    default int addIntentOptions(int p0, int p1, int p2, android.content.ComponentName p3, android.content.Intent[] p4, android.content.Intent p5, int p6, android.view.MenuItem[] p7) { return 0; }
    default android.view.SubMenu addSubMenu(int p0) { return null; }
    default android.view.SubMenu addSubMenu(int p0, int p1, int p2, int p3) { return null; }
    default android.view.SubMenu addSubMenu(int p0, int p1, int p2, java.lang.CharSequence p3) { return null; }
    default android.view.SubMenu addSubMenu(java.lang.CharSequence p0) { return null; }
    default void clear() {  }
    default void close() {  }
    default android.view.MenuItem findItem(int p0) { return null; }
    default android.view.MenuItem getItem(int p0) { return null; }
    default boolean hasVisibleItems() { return false; }
    default boolean isShortcutKey(int p0, android.view.KeyEvent p1) { return false; }
    default boolean performIdentifierAction(int p0, int p1) { return false; }
    default boolean performShortcut(int p0, android.view.KeyEvent p1, int p2) { return false; }
    default void removeGroup(int p0) {  }
    default void removeItem(int p0) {  }
    default void setGroupCheckable(int p0, boolean p1, boolean p2) {  }
    default void setGroupDividerEnabled(boolean p0) {  }
    default void setGroupEnabled(int p0, boolean p1) {  }
    default void setGroupVisible(int p0, boolean p1) {  }
    default void setQwertyMode(boolean p0) {  }
    default int size() { return 0; }
}
