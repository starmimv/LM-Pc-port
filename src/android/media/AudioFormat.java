package android.media;
public class AudioFormat {
    public static final int ENCODING_INVALID = 0, ENCODING_DEFAULT = 1, ENCODING_PCM_16BIT = 2, ENCODING_PCM_8BIT = 3, ENCODING_PCM_FLOAT = 4;
    public static final int CHANNEL_INVALID = 0, CHANNEL_OUT_MONO = 4, CHANNEL_OUT_STEREO = 12;
    private int encoding = ENCODING_PCM_16BIT, sampleRate = 44100, channelMask = CHANNEL_OUT_STEREO;
    public AudioFormat() {}
    public int getChannelCount() { return Math.max(1, Integer.bitCount(channelMask)); }
    public int getChannelIndexMask() { return 0; }
    public int getChannelMask() { return channelMask; }
    public int getEncoding() { return encoding; }
    public int getSampleRate() { return sampleRate; }
    public static class Builder {
        private final AudioFormat f = new AudioFormat();
        public Builder() {}
        public android.media.AudioFormat build() { return f; }
        public android.media.AudioFormat.Builder setChannelMask(int p0) { f.channelMask = p0; return this; }
        public android.media.AudioFormat.Builder setEncoding(int p0) { f.encoding = p0; return this; }
        public android.media.AudioFormat.Builder setSampleRate(int p0) { f.sampleRate = p0; return this; }
    }
}
