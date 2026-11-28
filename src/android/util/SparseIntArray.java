package android.util;
public class SparseIntArray {
    private final java.util.HashMap<Integer, Integer> m = new java.util.HashMap<>();
    public SparseIntArray() {}
    public synchronized void clear() { m.clear(); }
    public synchronized void delete(int k) { m.remove(k); }
    public synchronized int get(int k, int d) { Integer v = m.get(k); return v == null ? d : v; }
    public synchronized int get(int k) { return get(k, 0); }
    public synchronized void put(int k, int v) { m.put(k, v); }
    public synchronized int size() { return m.size(); }
    private synchronized java.util.List<Integer> keys() { java.util.List<Integer> l = new java.util.ArrayList<>(m.keySet()); java.util.Collections.sort(l); return l; }
    public synchronized int keyAt(int i) { return keys().get(i); }
    public synchronized int valueAt(int i) { return m.get(keys().get(i)); }
}
