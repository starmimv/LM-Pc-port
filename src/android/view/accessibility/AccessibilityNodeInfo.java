package android.view.accessibility;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class AccessibilityNodeInfo {
    public AccessibilityNodeInfo() {}
    public void addAction(int p0) {  }
    public void addAction(android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction p0) {  }
    public void addChild(android.view.View p0) {  }
    public void addChild(android.view.View p0, int p1) {  }
    public boolean canOpenPopup() { return false; }
    public boolean equals(java.lang.Object p0) { return false; }
    public java.util.List findAccessibilityNodeInfosByText(java.lang.String p0) { return null; }
    public java.util.List findAccessibilityNodeInfosByViewId(java.lang.String p0) { return null; }
    public android.view.accessibility.AccessibilityNodeInfo findFocus(int p0) { return this; }
    public android.view.accessibility.AccessibilityNodeInfo focusSearch(int p0) { return this; }
    public java.util.List getActionList() { return null; }
    public int getActions() { return 0; }
    public void getBoundsInParent(android.graphics.Rect p0) {  }
    public void getBoundsInScreen(android.graphics.Rect p0) {  }
    public android.view.accessibility.AccessibilityNodeInfo getChild(int p0) { return this; }
    public int getChildCount() { return 0; }
    public java.lang.CharSequence getClassName() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo.CollectionInfo getCollectionInfo() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo getCollectionItemInfo() { return null; }
    public java.lang.CharSequence getContentDescription() { return null; }
    public int getDrawingOrder() { return 0; }
    public java.lang.CharSequence getError() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo() { return null; }
    public android.os.Bundle getExtras() { return null; }
    public java.lang.CharSequence getHintText() { return null; }
    public int getInputType() { return 0; }
    public android.view.accessibility.AccessibilityNodeInfo getLabelFor() { return this; }
    public android.view.accessibility.AccessibilityNodeInfo getLabeledBy() { return this; }
    public int getLiveRegion() { return 0; }
    public int getMaxTextLength() { return 0; }
    public int getMovementGranularities() { return 0; }
    public java.lang.CharSequence getPackageName() { return null; }
    public java.lang.CharSequence getPaneTitle() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo getParent() { return this; }
    public android.view.accessibility.AccessibilityNodeInfo.RangeInfo getRangeInfo() { return null; }
    public java.lang.CharSequence getStateDescription() { return null; }
    public java.lang.CharSequence getText() { return null; }
    public int getTextSelectionEnd() { return 0; }
    public int getTextSelectionStart() { return 0; }
    public java.lang.CharSequence getTooltipText() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo getTouchDelegateInfo() { return null; }
    public android.view.accessibility.AccessibilityNodeInfo getTraversalAfter() { return this; }
    public android.view.accessibility.AccessibilityNodeInfo getTraversalBefore() { return this; }
    public java.lang.String getViewIdResourceName() { return null; }
    public android.view.accessibility.AccessibilityWindowInfo getWindow() { return null; }
    public int getWindowId() { return 0; }
    public int hashCode() { return 0; }
    public boolean isAccessibilityFocused() { return false; }
    public boolean isCheckable() { return false; }
    public boolean isChecked() { return false; }
    public boolean isClickable() { return false; }
    public boolean isContentInvalid() { return false; }
    public boolean isContextClickable() { return false; }
    public boolean isDismissable() { return false; }
    public boolean isEditable() { return false; }
    public boolean isEnabled() { return false; }
    public boolean isFocusable() { return false; }
    public boolean isFocused() { return false; }
    public boolean isHeading() { return false; }
    public boolean isImportantForAccessibility() { return false; }
    public boolean isLongClickable() { return false; }
    public boolean isMultiLine() { return false; }
    public boolean isPassword() { return false; }
    public boolean isScreenReaderFocusable() { return false; }
    public boolean isScrollable() { return false; }
    public boolean isSelected() { return false; }
    public boolean isShowingHintText() { return false; }
    public boolean isTextEntryKey() { return false; }
    public boolean isTextSelectable() { return false; }
    public boolean isVisibleToUser() { return false; }
    public static android.view.accessibility.AccessibilityNodeInfo obtain() { return null; }
    public static android.view.accessibility.AccessibilityNodeInfo obtain(android.view.View p0) { return null; }
    public static android.view.accessibility.AccessibilityNodeInfo obtain(android.view.View p0, int p1) { return null; }
    public static android.view.accessibility.AccessibilityNodeInfo obtain(android.view.accessibility.AccessibilityNodeInfo p0) { return null; }
    public boolean performAction(int p0) { return false; }
    public boolean performAction(int p0, android.os.Bundle p1) { return false; }
    public void recycle() {  }
    public boolean refresh() { return false; }
    public boolean removeAction(android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction p0) { return false; }
    public boolean removeChild(android.view.View p0) { return false; }
    public boolean removeChild(android.view.View p0, int p1) { return false; }
    public void setAccessibilityFocused(boolean p0) {  }
    public void setBoundsInParent(android.graphics.Rect p0) {  }
    public void setBoundsInScreen(android.graphics.Rect p0) {  }
    public void setCanOpenPopup(boolean p0) {  }
    public void setCheckable(boolean p0) {  }
    public void setChecked(boolean p0) {  }
    public void setClassName(java.lang.CharSequence p0) {  }
    public void setClickable(boolean p0) {  }
    public void setCollectionInfo(android.view.accessibility.AccessibilityNodeInfo.CollectionInfo p0) {  }
    public void setCollectionItemInfo(android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo p0) {  }
    public void setContentDescription(java.lang.CharSequence p0) {  }
    public void setContentInvalid(boolean p0) {  }
    public void setContextClickable(boolean p0) {  }
    public void setDismissable(boolean p0) {  }
    public void setDrawingOrder(int p0) {  }
    public void setEditable(boolean p0) {  }
    public void setEnabled(boolean p0) {  }
    public void setError(java.lang.CharSequence p0) {  }
    public void setFocusable(boolean p0) {  }
    public void setFocused(boolean p0) {  }
    public void setHeading(boolean p0) {  }
    public void setHintText(java.lang.CharSequence p0) {  }
    public void setImportantForAccessibility(boolean p0) {  }
    public void setInputType(int p0) {  }
    public void setLabelFor(android.view.View p0) {  }
    public void setLabelFor(android.view.View p0, int p1) {  }
    public void setLabeledBy(android.view.View p0) {  }
    public void setLabeledBy(android.view.View p0, int p1) {  }
    public void setLiveRegion(int p0) {  }
    public void setLongClickable(boolean p0) {  }
    public void setMaxTextLength(int p0) {  }
    public void setMovementGranularities(int p0) {  }
    public void setMultiLine(boolean p0) {  }
    public void setPackageName(java.lang.CharSequence p0) {  }
    public void setPaneTitle(java.lang.CharSequence p0) {  }
    public void setParent(android.view.View p0) {  }
    public void setParent(android.view.View p0, int p1) {  }
    public void setPassword(boolean p0) {  }
    public void setRangeInfo(android.view.accessibility.AccessibilityNodeInfo.RangeInfo p0) {  }
    public void setScreenReaderFocusable(boolean p0) {  }
    public void setScrollable(boolean p0) {  }
    public void setSelected(boolean p0) {  }
    public void setShowingHintText(boolean p0) {  }
    public void setSource(android.view.View p0) {  }
    public void setSource(android.view.View p0, int p1) {  }
    public void setStateDescription(java.lang.CharSequence p0) {  }
    public void setText(java.lang.CharSequence p0) {  }
    public void setTextEntryKey(boolean p0) {  }
    public void setTextSelectable(boolean p0) {  }
    public void setTextSelection(int p0, int p1) {  }
    public void setTooltipText(java.lang.CharSequence p0) {  }
    public void setTouchDelegateInfo(android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo p0) {  }
    public void setTraversalAfter(android.view.View p0) {  }
    public void setTraversalAfter(android.view.View p0, int p1) {  }
    public void setTraversalBefore(android.view.View p0) {  }
    public void setTraversalBefore(android.view.View p0, int p1) {  }
    public void setViewIdResourceName(java.lang.String p0) {  }
    public void setVisibleToUser(boolean p0) {  }
    public static class AccessibilityAction {
        public AccessibilityAction() {}
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_CONTEXT_CLICK;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_HIDE_TOOLTIP;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_IME_ENTER;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_MOVE_WINDOW;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_PAGE_DOWN;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_PAGE_LEFT;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_PAGE_RIGHT;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_PAGE_UP;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_PRESS_AND_HOLD;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SCROLL_DOWN;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SCROLL_LEFT;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SCROLL_RIGHT;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SCROLL_TO_POSITION;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SCROLL_UP;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SET_PROGRESS;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SHOW_ON_SCREEN;
        public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction ACTION_SHOW_TOOLTIP;
        public AccessibilityAction(int p0, java.lang.CharSequence p1) {}
        public int getId() { return 0; }
        public java.lang.CharSequence getLabel() { return null; }
    }
    public static class CollectionInfo {
        public CollectionInfo() {}
        public int getColumnCount() { return 0; }
        public int getRowCount() { return 0; }
        public int getSelectionMode() { return 0; }
        public boolean isHierarchical() { return false; }
        public static android.view.accessibility.AccessibilityNodeInfo.CollectionInfo obtain(int p0, int p1, boolean p2) { return null; }
        public static android.view.accessibility.AccessibilityNodeInfo.CollectionInfo obtain(int p0, int p1, boolean p2, int p3) { return null; }
    }
    public static class CollectionItemInfo {
        public CollectionItemInfo() {}
        public int getColumnIndex() { return 0; }
        public int getColumnSpan() { return 0; }
        public int getRowIndex() { return 0; }
        public int getRowSpan() { return 0; }
        public boolean isHeading() { return false; }
        public boolean isSelected() { return false; }
        public static android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo obtain(int p0, int p1, int p2, int p3, boolean p4) { return null; }
        public static android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo obtain(int p0, int p1, int p2, int p3, boolean p4, boolean p5) { return null; }
    }
    public static class ExtraRenderingInfo {
        public ExtraRenderingInfo() {}
    }
    public static class RangeInfo {
        public RangeInfo() {}
        public float getCurrent() { return 0; }
        public float getMax() { return 0; }
        public float getMin() { return 0; }
        public int getType() { return 0; }
        public static android.view.accessibility.AccessibilityNodeInfo.RangeInfo obtain(int p0, float p1, float p2, float p3) { return null; }
    }
    public static class TouchDelegateInfo {
        public TouchDelegateInfo() {}
        public TouchDelegateInfo(java.util.Map p0) {}
        public android.graphics.Region getRegionAt(int p0) { return null; }
        public int getRegionCount() { return 0; }
        public android.view.accessibility.AccessibilityNodeInfo getTargetForRegion(android.graphics.Region p0) { return null; }
    }
}
