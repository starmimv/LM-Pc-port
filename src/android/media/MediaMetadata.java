package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class MediaMetadata {
    public MediaMetadata() {}
    public static android.os.Parcelable.Creator CREATOR;
    public android.graphics.Bitmap getBitmap(java.lang.String p0) { return null; }
    public long getLong(java.lang.String p0) { return 0; }
    public android.media.Rating getRating(java.lang.String p0) { return null; }
    public java.lang.CharSequence getText(java.lang.String p0) { return null; }
    public java.util.Set keySet() { return null; }
    public void writeToParcel(android.os.Parcel p0, int p1) {  }
    public static class Builder {
        public Builder() {}
        public android.media.MediaMetadata build() { return desktop.Env.newStub(android.media.MediaMetadata.class); }
        public android.media.MediaMetadata.Builder putBitmap(java.lang.String p0, android.graphics.Bitmap p1) { return this; }
        public android.media.MediaMetadata.Builder putLong(java.lang.String p0, long p1) { return this; }
        public android.media.MediaMetadata.Builder putRating(java.lang.String p0, android.media.Rating p1) { return this; }
        public android.media.MediaMetadata.Builder putString(java.lang.String p0, java.lang.String p1) { return this; }
        public android.media.MediaMetadata.Builder putText(java.lang.String p0, java.lang.CharSequence p1) { return this; }
    }
}
