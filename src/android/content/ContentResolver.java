package android.content;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ContentResolver {
    public ContentResolver() {}
    public android.os.Bundle call(android.net.Uri p0, java.lang.String p1, java.lang.String p2, android.os.Bundle p3) { return null; }
    public java.lang.String getType(android.net.Uri p0) { return null; }
    public android.content.res.AssetFileDescriptor openAssetFileDescriptor(android.net.Uri p0, java.lang.String p1) { return null; }
    public android.os.ParcelFileDescriptor openFileDescriptor(android.net.Uri p0, java.lang.String p1) { return null; }
    public android.os.ParcelFileDescriptor openFileDescriptor(android.net.Uri p0, java.lang.String p1, android.os.CancellationSignal p2) { return null; }
    public java.io.InputStream openInputStream(android.net.Uri p0) { return null; }
    public java.io.OutputStream openOutputStream(android.net.Uri p0) { return null; }
    public android.content.res.AssetFileDescriptor openTypedAssetFileDescriptor(android.net.Uri p0, java.lang.String p1, android.os.Bundle p2) { return null; }
    public android.database.Cursor query(android.net.Uri p0, java.lang.String[] p1, java.lang.String p2, java.lang.String[] p3, java.lang.String p4) { return null; }
    public android.database.Cursor query(android.net.Uri p0, java.lang.String[] p1, java.lang.String p2, java.lang.String[] p3, java.lang.String p4, android.os.CancellationSignal p5) { return null; }
    public void registerContentObserver(android.net.Uri p0, boolean p1, android.database.ContentObserver p2) {  }
    public void unregisterContentObserver(android.database.ContentObserver p0) {  }
    public static void validateSyncExtrasBundle(android.os.Bundle p0) {  }
}
