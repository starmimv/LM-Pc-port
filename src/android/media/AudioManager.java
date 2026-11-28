package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class AudioManager {
    public AudioManager() {}
    public int abandonAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener p0) { return 0; }
    public void adjustStreamVolume(int p0, int p1, int p2) {  }
    public int generateAudioSessionId() { return 0; }
    public java.util.List getActiveRecordingConfigurations() { return null; }
    public android.media.AudioDeviceInfo[] getDevices(int p0) { return null; }
    public int getMode() { return 0; }
    public java.lang.String getProperty(java.lang.String p0) { return p0 != null && p0.contains("SAMPLE_RATE") ? "44100" : "256"; }
    public int getRingerMode() { return 0; }
    public android.media.Spatializer getSpatializer() { return null; }
    public int getStreamMaxVolume(int p0) { return 15; }
    public int getStreamMinVolume(int p0) { return 0; }
    public int getStreamVolume(int p0) { return 10; }
    public boolean isBluetoothScoOn() { return false; }
    public boolean isMicrophoneMute() { return false; }
    public boolean isMusicActive() { return false; }
    public boolean isSpeakerphoneOn() { return false; }
    public boolean isStreamMute(int p0) { return false; }
    public boolean isVolumeFixed() { return false; }
    public void playSoundEffect(int p0) {  }
    public void registerMediaButtonEventReceiver(android.app.PendingIntent p0) {  }
    public void registerMediaButtonEventReceiver(android.content.ComponentName p0) {  }
    public void registerRemoteControlClient(android.media.RemoteControlClient p0) {  }
    public int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener p0, int p1, int p2) { return 0; }
    public void setStreamVolume(int p0, int p1, int p2) {  }
    public void unregisterMediaButtonEventReceiver(android.app.PendingIntent p0) {  }
    public void unregisterMediaButtonEventReceiver(android.content.ComponentName p0) {  }
    public void unregisterRemoteControlClient(android.media.RemoteControlClient p0) {  }
    public static interface OnAudioFocusChangeListener {
    }
}
