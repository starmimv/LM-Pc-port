package android.hardware;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Camera {
    public Camera() {}
    public void addCallbackBuffer(byte[] p0) {  }
    public static void getCameraInfo(int p0, android.hardware.Camera.CameraInfo p1) {  }
    public static int getNumberOfCameras() { return 0; }
    public android.hardware.Camera.Parameters getParameters() { return null; }
    public static android.hardware.Camera open(int p0) { return null; }
    public void release() {  }
    public void setDisplayOrientation(int p0) {  }
    public void setErrorCallback(android.hardware.Camera.ErrorCallback p0) {  }
    public void setParameters(android.hardware.Camera.Parameters p0) {  }
    public void setPreviewCallbackWithBuffer(android.hardware.Camera.PreviewCallback p0) {  }
    public void setPreviewTexture(android.graphics.SurfaceTexture p0) {  }
    public void startPreview() {  }
    public void stopPreview() {  }
    public static class CameraInfo {
        public CameraInfo() {}
        public int facing;
        public int orientation;
    }
    public static interface ErrorCallback {
    }
    public static class Parameters {
        public Parameters() {}
        public java.util.List getSupportedFocusModes() { return null; }
        public java.util.List getSupportedPictureSizes() { return null; }
        public java.util.List getSupportedPreviewFpsRange() { return null; }
        public java.util.List getSupportedPreviewSizes() { return null; }
        public boolean isVideoStabilizationSupported() { return false; }
        public void setFocusMode(java.lang.String p0) {  }
        public void setPictureSize(int p0, int p1) {  }
        public void setPreviewFormat(int p0) {  }
        public void setPreviewFpsRange(int p0, int p1) {  }
        public void setPreviewSize(int p0, int p1) {  }
        public void setVideoStabilization(boolean p0) {  }
    }
    public static interface PreviewCallback {
    }
    public static class Size {
        public Size() {}
        public int height;
        public int width;
    }
}
