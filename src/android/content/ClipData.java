package android.content;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ClipData {
    public ClipData() {}
    public ClipData(android.content.ClipDescription p0, android.content.ClipData.Item p1) {}
    public ClipData(java.lang.CharSequence p0, java.lang.String[] p1, android.content.ClipData.Item p2) {}
    public void addItem(android.content.ClipData.Item p0) {  }
    public android.content.ClipDescription getDescription() { return null; }
    public android.content.ClipData.Item getItemAt(int p0) { return null; }
    public int getItemCount() { return 0; }
    public static android.content.ClipData newIntent(java.lang.CharSequence p0, android.content.Intent p1) { return null; }
    public static android.content.ClipData newPlainText(java.lang.CharSequence p0, java.lang.CharSequence p1) { return null; }
    public static android.content.ClipData newUri(android.content.ContentResolver p0, java.lang.CharSequence p1, android.net.Uri p2) { return null; }
    public static class Item {
        public Item() {}
        public Item(android.net.Uri p0) {}
        public Item(java.lang.CharSequence p0, android.content.Intent p1, android.net.Uri p2) {}
        public Item(java.lang.CharSequence p0, java.lang.String p1, android.content.Intent p2, android.net.Uri p3) {}
        public java.lang.CharSequence coerceToStyledText(android.content.Context p0) { return null; }
        public java.lang.CharSequence coerceToText(android.content.Context p0) { return null; }
        public java.lang.String getHtmlText() { return null; }
        public android.content.Intent getIntent() { return null; }
        public java.lang.CharSequence getText() { return null; }
        public android.view.textclassifier.TextLinks getTextLinks() { return null; }
        public android.net.Uri getUri() { return null; }
    }
}
