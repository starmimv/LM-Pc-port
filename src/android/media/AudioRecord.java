package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class AudioRecord {
    public AudioRecord() {}
    public AudioRecord(int p0, int p1, int p2, int p3, int p4) {}
    public int getAudioFormat() { return 0; }
    public int getAudioSessionId() { return 0; }
    public int getAudioSource() { return 0; }
    public int getBufferSizeInFrames() { return 0; }
    public int getChannelCount() { return 0; }
    public android.media.AudioFormat getFormat() { return null; }
    public static int getMinBufferSize(int p0, int p1, int p2) { return 0; }
    public int getRecordingState() { return 0; }
    public android.media.AudioDeviceInfo getRoutedDevice() { return null; }
    public int getSampleRate() { return 0; }
    public int getState() { return 0; }
    public int getTimestamp(android.media.AudioTimestamp p0, int p1) { return 0; }
    public int read(java.nio.ByteBuffer p0, int p1) { return 0; }
    public void release() {  }
    public boolean setPreferredDevice(android.media.AudioDeviceInfo p0) { return false; }
    public void startRecording() {  }
    public void stop() {  }
    public static class Builder {
        public Builder() {}
        public android.media.AudioRecord build() { return desktop.Env.newStub(android.media.AudioRecord.class); }
        public android.media.AudioRecord.Builder setAudioFormat(android.media.AudioFormat p0) { return this; }
        public android.media.AudioRecord.Builder setAudioSource(int p0) { return this; }
        public android.media.AudioRecord.Builder setBufferSizeInBytes(int p0) { return this; }
    }
}
