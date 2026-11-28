package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface MenuItem {
    default boolean collapseActionView() { return false; }
    default boolean expandActionView() { return false; }
    default android.view.ActionProvider getActionProvider() { return null; }
    default android.view.View getActionView() { return null; }
    default int getAlphabeticModifiers() { return 0; }
    default char getAlphabeticShortcut() { return 0; }
    default java.lang.CharSequence getContentDescription() { return null; }
    default int getGroupId() { return 0; }
    default android.graphics.drawable.Drawable getIcon() { return null; }
    default android.content.res.ColorStateList getIconTintList() { return null; }
    default android.graphics.PorterDuff.Mode getIconTintMode() { return null; }
    default android.content.Intent getIntent() { return null; }
    default int getItemId() { return 0; }
    default android.view.ContextMenu.ContextMenuInfo getMenuInfo() { return null; }
    default int getNumericModifiers() { return 0; }
    default char getNumericShortcut() { return 0; }
    default int getOrder() { return 0; }
    default android.view.SubMenu getSubMenu() { return null; }
    default java.lang.CharSequence getTitle() { return null; }
    default java.lang.CharSequence getTitleCondensed() { return null; }
    default java.lang.CharSequence getTooltipText() { return null; }
    default boolean hasSubMenu() { return false; }
    default boolean isActionViewExpanded() { return false; }
    default boolean isCheckable() { return false; }
    default boolean isChecked() { return false; }
    default boolean isEnabled() { return false; }
    default boolean isVisible() { return false; }
    default android.view.MenuItem setActionProvider(android.view.ActionProvider p0) { return null; }
    default android.view.MenuItem setActionView(int p0) { return null; }
    default android.view.MenuItem setActionView(android.view.View p0) { return null; }
    default android.view.MenuItem setAlphabeticShortcut(char p0) { return null; }
    default android.view.MenuItem setAlphabeticShortcut(char p0, int p1) { return null; }
    default android.view.MenuItem setCheckable(boolean p0) { return null; }
    default android.view.MenuItem setChecked(boolean p0) { return null; }
    default android.view.MenuItem setContentDescription(java.lang.CharSequence p0) { return null; }
    default android.view.MenuItem setEnabled(boolean p0) { return null; }
    default android.view.MenuItem setIcon(int p0) { return null; }
    default android.view.MenuItem setIcon(android.graphics.drawable.Drawable p0) { return null; }
    default android.view.MenuItem setIconTintList(android.content.res.ColorStateList p0) { return null; }
    default android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode p0) { return null; }
    default android.view.MenuItem setIntent(android.content.Intent p0) { return null; }
    default android.view.MenuItem setNumericShortcut(char p0) { return null; }
    default android.view.MenuItem setNumericShortcut(char p0, int p1) { return null; }
    default android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener p0) { return null; }
    default android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener p0) { return null; }
    default android.view.MenuItem setShortcut(char p0, char p1) { return null; }
    default android.view.MenuItem setShortcut(char p0, char p1, int p2, int p3) { return null; }
    default void setShowAsAction(int p0) {  }
    default android.view.MenuItem setTitle(int p0) { return null; }
    default android.view.MenuItem setTitle(java.lang.CharSequence p0) { return null; }
    default android.view.MenuItem setTitleCondensed(java.lang.CharSequence p0) { return null; }
    default android.view.MenuItem setTooltipText(java.lang.CharSequence p0) { return null; }
    default android.view.MenuItem setVisible(boolean p0) { return null; }
    public static interface OnActionExpandListener {
        default boolean onMenuItemActionCollapse(android.view.MenuItem p0) { return false; }
        default boolean onMenuItemActionExpand(android.view.MenuItem p0) { return false; }
    }
    public static interface OnMenuItemClickListener {
        default boolean onMenuItemClick(android.view.MenuItem p0) { return false; }
    }
}
