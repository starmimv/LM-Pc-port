package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class RemoteControlClient {
    public RemoteControlClient() {}
    public RemoteControlClient(android.app.PendingIntent p0) {}
    public android.media.RemoteControlClient.MetadataEditor editMetadata(boolean p0) { return null; }
    public void setMetadataUpdateListener(android.media.RemoteControlClient.OnMetadataUpdateListener p0) {  }
    public void setPlaybackPositionUpdateListener(android.media.RemoteControlClient.OnPlaybackPositionUpdateListener p0) {  }
    public void setPlaybackState(int p0) {  }
    public void setPlaybackState(int p0, long p1, float p2) {  }
    public void setTransportControlFlags(int p0) {  }
    public static class MetadataEditor {
        public MetadataEditor() {}
        public void addEditableKey(int p0) {  }
        public void apply() {  }
        public android.media.RemoteControlClient.MetadataEditor putBitmap(int p0, android.graphics.Bitmap p1) { return this; }
        public android.media.RemoteControlClient.MetadataEditor putLong(int p0, long p1) { return this; }
        public android.media.RemoteControlClient.MetadataEditor putString(int p0, java.lang.String p1) { return this; }
    }
    public static interface OnMetadataUpdateListener {
    }
    public static interface OnPlaybackPositionUpdateListener {
    }
}
