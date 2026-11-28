package android.media.browse;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class MediaBrowser {
    public MediaBrowser() {}
    public MediaBrowser(android.content.Context p0, android.content.ComponentName p1, android.media.browse.MediaBrowser.ConnectionCallback p2, android.os.Bundle p3) {}
    public void connect() {  }
    public void disconnect() {  }
    public android.os.Bundle getExtras() { return null; }
    public void getItem(java.lang.String p0, android.media.browse.MediaBrowser.ItemCallback p1) {  }
    public java.lang.String getRoot() { return null; }
    public android.content.ComponentName getServiceComponent() { return null; }
    public android.media.session.MediaSession.Token getSessionToken() { return null; }
    public boolean isConnected() { return false; }
    public void subscribe(java.lang.String p0, android.media.browse.MediaBrowser.SubscriptionCallback p1) {  }
    public void subscribe(java.lang.String p0, android.os.Bundle p1, android.media.browse.MediaBrowser.SubscriptionCallback p2) {  }
    public void unsubscribe(java.lang.String p0) {  }
    public void unsubscribe(java.lang.String p0, android.media.browse.MediaBrowser.SubscriptionCallback p1) {  }
    public static class ConnectionCallback {
        public ConnectionCallback() {}
    }
    public static class ItemCallback {
        public ItemCallback() {}
    }
    public static class MediaItem {
        public MediaItem() {}
        public static android.os.Parcelable.Creator CREATOR;
        public android.media.MediaDescription getDescription() { return null; }
        public int getFlags() { return 0; }
        public void writeToParcel(android.os.Parcel p0, int p1) {  }
    }
    public static class SubscriptionCallback {
        public SubscriptionCallback() {}
    }
}
