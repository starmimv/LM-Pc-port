package android.media;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Spatializer {
    public Spatializer() {}
    public void addOnSpatializerStateChangedListener(java.util.concurrent.Executor p0, android.media.Spatializer.OnSpatializerStateChangedListener p1) {  }
    public boolean canBeSpatialized(android.media.AudioAttributes p0, android.media.AudioFormat p1) { return false; }
    public int getImmersiveAudioLevel() { return 0; }
    public boolean isAvailable() { return false; }
    public boolean isEnabled() { return false; }
    public void removeOnSpatializerStateChangedListener(android.media.Spatializer.OnSpatializerStateChangedListener p0) {  }
    public static interface OnSpatializerStateChangedListener {
    }
}
