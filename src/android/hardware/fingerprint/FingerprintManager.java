package android.hardware.fingerprint;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class FingerprintManager {
    public FingerprintManager() {}
    public void authenticate(android.hardware.fingerprint.FingerprintManager.CryptoObject p0, android.os.CancellationSignal p1, int p2, android.hardware.fingerprint.FingerprintManager.AuthenticationCallback p3, android.os.Handler p4) {  }
    public boolean hasEnrolledFingerprints() { return false; }
    public boolean isHardwareDetected() { return false; }
    public static class AuthenticationCallback {
        public AuthenticationCallback() {}
    }
    public static class AuthenticationResult {
        public AuthenticationResult() {}
        public android.hardware.fingerprint.FingerprintManager.CryptoObject getCryptoObject() { return null; }
    }
    public static class CryptoObject {
        public CryptoObject() {}
        public CryptoObject(java.security.Signature p0) {}
        public CryptoObject(javax.crypto.Cipher p0) {}
        public CryptoObject(javax.crypto.Mac p0) {}
        public javax.crypto.Cipher getCipher() { return null; }
        public javax.crypto.Mac getMac() { return null; }
        public java.security.Signature getSignature() { return null; }
    }
}
