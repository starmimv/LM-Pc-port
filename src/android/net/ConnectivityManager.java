package android.net;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class ConnectivityManager {
    public ConnectivityManager() {}
    public android.net.Network getActiveNetwork() { return null; }
    public android.net.NetworkInfo getActiveNetworkInfo() { return null; }
    public android.net.Network[] getAllNetworks() { return null; }
    public android.net.LinkProperties getLinkProperties(android.net.Network p0) { return null; }
    public android.net.NetworkCapabilities getNetworkCapabilities(android.net.Network p0) { return null; }
    public android.net.NetworkInfo getNetworkInfo(int p0) { return null; }
    public android.net.NetworkInfo getNetworkInfo(android.net.Network p0) { return null; }
    public int getRestrictBackgroundStatus() { return 0; }
    public boolean isActiveNetworkMetered() { return false; }
    public void registerDefaultNetworkCallback(android.net.ConnectivityManager.NetworkCallback p0) {  }
    public void registerNetworkCallback(android.net.NetworkRequest p0, android.net.ConnectivityManager.NetworkCallback p1) {  }
    public void requestNetwork(android.net.NetworkRequest p0, android.net.ConnectivityManager.NetworkCallback p1) {  }
    public void unregisterNetworkCallback(android.net.ConnectivityManager.NetworkCallback p0) {  }
    public static class NetworkCallback {
        public NetworkCallback() {}
    }
}
