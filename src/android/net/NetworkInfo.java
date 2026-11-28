package android.net;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class NetworkInfo {
    public NetworkInfo() {}
    public android.net.NetworkInfo.DetailedState getDetailedState() { return null; }
    public int getSubtype() { return 0; }
    public int getType() { return 0; }
    public boolean isConnected() { return false; }
    public boolean isConnectedOrConnecting() { return false; }
    public boolean isRoaming() { return false; }
    public static class DetailedState {
        public DetailedState() {}
        public static android.net.NetworkInfo.DetailedState AUTHENTICATING;
        public static android.net.NetworkInfo.DetailedState BLOCKED;
        public static android.net.NetworkInfo.DetailedState CAPTIVE_PORTAL_CHECK;
        public static android.net.NetworkInfo.DetailedState CONNECTED;
        public static android.net.NetworkInfo.DetailedState CONNECTING;
        public static android.net.NetworkInfo.DetailedState DISCONNECTED;
        public static android.net.NetworkInfo.DetailedState DISCONNECTING;
        public static android.net.NetworkInfo.DetailedState FAILED;
        public static android.net.NetworkInfo.DetailedState IDLE;
        public static android.net.NetworkInfo.DetailedState OBTAINING_IPADDR;
        public static android.net.NetworkInfo.DetailedState SCANNING;
        public static android.net.NetworkInfo.DetailedState SUSPENDED;
        public static android.net.NetworkInfo.DetailedState VERIFYING_POOR_LINK;
        public int ordinal() { return 0; }
    }
}
