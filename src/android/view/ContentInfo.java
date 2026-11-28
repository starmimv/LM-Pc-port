package android.view;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ContentInfo {
    public ContentInfo() {}
    public android.content.ClipData getClip() { return null; }
    public android.os.Bundle getExtras() { return null; }
    public int getFlags() { return 0; }
    public android.net.Uri getLinkUri() { return null; }
    public int getSource() { return 0; }
    public static class Builder {
        public Builder() {}
        public Builder(android.content.ClipData p0, int p1) {}
        public Builder(android.view.ContentInfo p0) {}
        public android.view.ContentInfo build() { return desktop.Env.newStub(android.view.ContentInfo.class); }
        public android.view.ContentInfo.Builder setClip(android.content.ClipData p0) { return this; }
        public android.view.ContentInfo.Builder setExtras(android.os.Bundle p0) { return this; }
        public android.view.ContentInfo.Builder setFlags(int p0) { return this; }
        public android.view.ContentInfo.Builder setLinkUri(android.net.Uri p0) { return this; }
        public android.view.ContentInfo.Builder setSource(int p0) { return this; }
    }
}
