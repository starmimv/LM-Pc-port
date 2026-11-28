package android.content;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Intent {
    public Intent() {}
    public static android.os.Parcelable.Creator CREATOR;
    public Intent(android.content.Context p0, java.lang.Class p1) {}
    public Intent(android.content.Intent p0) {}
    public Intent(java.lang.String p0) {}
    public Intent(java.lang.String p0, android.net.Uri p1) {}
    public android.content.Intent addCategory(java.lang.String p0) { return this; }
    public android.content.Intent addFlags(int p0) { return this; }
    public static android.content.Intent createChooser(android.content.Intent p0, java.lang.CharSequence p1) { return null; }
    public java.lang.String getAction() { return null; }
    public boolean getBooleanExtra(java.lang.String p0, boolean p1) { return false; }
    public android.os.Bundle getBundleExtra(java.lang.String p0) { return null; }
    public byte[] getByteArrayExtra(java.lang.String p0) { return null; }
    public java.util.Set getCategories() { return null; }
    public java.lang.CharSequence getCharSequenceExtra(java.lang.String p0) { return null; }
    public android.content.ClipData getClipData() { return null; }
    public android.content.ComponentName getComponent() { return null; }
    public android.net.Uri getData() { return null; }
    public android.os.Bundle getExtras() { return null; }
    public int getFlags() { return 0; }
    public java.lang.String getIdentifier() { return null; }
    public int[] getIntArrayExtra(java.lang.String p0) { return null; }
    public int getIntExtra(java.lang.String p0, int p1) { return 0; }
    public long getLongExtra(java.lang.String p0, long p1) { return 0; }
    public java.lang.String getPackage() { return null; }
    public java.util.ArrayList getParcelableArrayListExtra(java.lang.String p0) { return null; }
    public android.os.Parcelable getParcelableExtra(java.lang.String p0) { return null; }
    public java.lang.String getScheme() { return null; }
    public android.content.Intent getSelector() { return this; }
    public java.io.Serializable getSerializableExtra(java.lang.String p0) { return null; }
    public android.graphics.Rect getSourceBounds() { return null; }
    public java.lang.String[] getStringArrayExtra(java.lang.String p0) { return null; }
    public java.util.ArrayList getStringArrayListExtra(java.lang.String p0) { return null; }
    public java.lang.String getStringExtra(java.lang.String p0) { return null; }
    public java.lang.String getType() { return null; }
    public boolean hasCategory(java.lang.String p0) { return false; }
    public boolean hasExtra(java.lang.String p0) { return false; }
    public static android.content.Intent makeMainActivity(android.content.ComponentName p0) { return null; }
    public static android.content.Intent makeMainSelectorActivity(java.lang.String p0, java.lang.String p1) { return null; }
    public static android.content.Intent parseUri(java.lang.String p0, int p1) { return null; }
    public android.content.Intent putExtra(java.lang.String p0, int p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, long p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, android.os.Bundle p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, android.os.Parcelable p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, java.io.Serializable p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, java.lang.CharSequence p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, java.lang.String p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, boolean p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, byte[] p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, int[] p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, android.os.Parcelable[] p1) { return this; }
    public android.content.Intent putExtra(java.lang.String p0, java.lang.String[] p1) { return this; }
    public android.content.Intent putExtras(android.os.Bundle p0) { return this; }
    public android.content.Intent putParcelableArrayListExtra(java.lang.String p0, java.util.ArrayList p1) { return this; }
    public void removeExtra(java.lang.String p0) {  }
    public android.content.ComponentName resolveActivity(android.content.pm.PackageManager p0) { return null; }
    public java.lang.String resolveTypeIfNeeded(android.content.ContentResolver p0) { return null; }
    public android.content.Intent setAction(java.lang.String p0) { return this; }
    public android.content.Intent setClass(android.content.Context p0, java.lang.Class p1) { return this; }
    public android.content.Intent setClassName(android.content.Context p0, java.lang.String p1) { return this; }
    public android.content.Intent setClassName(java.lang.String p0, java.lang.String p1) { return this; }
    public void setClipData(android.content.ClipData p0) {  }
    public android.content.Intent setComponent(android.content.ComponentName p0) { return this; }
    public android.content.Intent setData(android.net.Uri p0) { return this; }
    public android.content.Intent setDataAndType(android.net.Uri p0, java.lang.String p1) { return this; }
    public void setExtrasClassLoader(java.lang.ClassLoader p0) {  }
    public android.content.Intent setFlags(int p0) { return this; }
    public android.content.Intent setIdentifier(java.lang.String p0) { return this; }
    public android.content.Intent setPackage(java.lang.String p0) { return this; }
    public void setSelector(android.content.Intent p0) {  }
    public void setSourceBounds(android.graphics.Rect p0) {  }
    public android.content.Intent setType(java.lang.String p0) { return this; }
    public java.lang.String toString() { return null; }
    public java.lang.String toURI() { return null; }
    public java.lang.String toUri(int p0) { return null; }
    public void writeToParcel(android.os.Parcel p0, int p1) {  }
    public static class ShortcutIconResource {
        public ShortcutIconResource() {}
        public static android.content.Intent.ShortcutIconResource fromContext(android.content.Context p0, int p1) { return null; }
    }
}
