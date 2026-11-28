package android.hardware.camera2;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class CaptureRequest {
    public CaptureRequest() {}
    public static android.hardware.camera2.CaptureRequest.Key CONTROL_AE_LOCK;
    public static android.hardware.camera2.CaptureRequest.Key CONTROL_AE_MODE;
    public static android.hardware.camera2.CaptureRequest.Key CONTROL_AE_TARGET_FPS_RANGE;
    public static android.hardware.camera2.CaptureRequest.Key CONTROL_AF_MODE;
    public static android.hardware.camera2.CaptureRequest.Key CONTROL_VIDEO_STABILIZATION_MODE;
    public static android.hardware.camera2.CaptureRequest.Key LENS_OPTICAL_STABILIZATION_MODE;
    public static class Builder {
        public Builder() {}
        public void addTarget(android.view.Surface p0) {  }
        public android.hardware.camera2.CaptureRequest build() { return desktop.Env.newStub(android.hardware.camera2.CaptureRequest.class); }
        public void set(android.hardware.camera2.CaptureRequest.Key p0, java.lang.Object p1) {  }
    }
    public static class Key {
        public Key() {}
    }
}
