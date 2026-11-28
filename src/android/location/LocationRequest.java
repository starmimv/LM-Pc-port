package android.location;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class LocationRequest {
    public LocationRequest() {}
    public static class Builder {
        public Builder() {}
        public Builder(long p0) {}
        public android.location.LocationRequest build() { return desktop.Env.newStub(android.location.LocationRequest.class); }
        public android.location.LocationRequest.Builder setDurationMillis(long p0) { return this; }
        public android.location.LocationRequest.Builder setMaxUpdateDelayMillis(long p0) { return this; }
        public android.location.LocationRequest.Builder setMaxUpdates(int p0) { return this; }
        public android.location.LocationRequest.Builder setMinUpdateDistanceMeters(float p0) { return this; }
        public android.location.LocationRequest.Builder setMinUpdateIntervalMillis(long p0) { return this; }
        public android.location.LocationRequest.Builder setQuality(int p0) { return this; }
    }
}
