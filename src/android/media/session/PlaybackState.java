package android.media.session;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class PlaybackState {
    public PlaybackState() {}
    public long getActions() { return 0; }
    public long getActiveQueueItemId() { return 0; }
    public long getBufferedPosition() { return 0; }
    public java.util.List getCustomActions() { return null; }
    public java.lang.CharSequence getErrorMessage() { return null; }
    public android.os.Bundle getExtras() { return null; }
    public long getLastPositionUpdateTime() { return 0; }
    public float getPlaybackSpeed() { return 0; }
    public long getPosition() { return 0; }
    public int getState() { return 0; }
    public static class Builder {
        public Builder() {}
        public android.media.session.PlaybackState.Builder addCustomAction(android.media.session.PlaybackState.CustomAction p0) { return this; }
        public android.media.session.PlaybackState build() { return desktop.Env.newStub(android.media.session.PlaybackState.class); }
        public android.media.session.PlaybackState.Builder setActions(long p0) { return this; }
        public android.media.session.PlaybackState.Builder setActiveQueueItemId(long p0) { return this; }
        public android.media.session.PlaybackState.Builder setBufferedPosition(long p0) { return this; }
        public android.media.session.PlaybackState.Builder setErrorMessage(java.lang.CharSequence p0) { return this; }
        public android.media.session.PlaybackState.Builder setExtras(android.os.Bundle p0) { return this; }
        public android.media.session.PlaybackState.Builder setState(int p0, long p1, float p2, long p3) { return this; }
    }
    public static class CustomAction {
        public CustomAction() {}
        public java.lang.String getAction() { return null; }
        public android.os.Bundle getExtras() { return null; }
        public int getIcon() { return 0; }
        public java.lang.CharSequence getName() { return null; }
        public static class Builder {
            public Builder() {}
            public Builder(java.lang.String p0, java.lang.CharSequence p1, int p2) {}
            public android.media.session.PlaybackState.CustomAction build() { return desktop.Env.newStub(android.media.session.PlaybackState.CustomAction.class); }
            public android.media.session.PlaybackState.CustomAction.Builder setExtras(android.os.Bundle p0) { return this; }
        }
    }
}
