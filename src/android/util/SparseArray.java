package android.util;

import java.util.TreeMap;
import java.util.ArrayList;

/** Implementacion real (los stubs generados no guardaban nada). */
public class SparseArray {
    private final TreeMap<Integer, Object> m = new TreeMap<>();
    private Integer[] keys;      // cache de claves ordenadas para keyAt/valueAt
    public SparseArray() {}
    public SparseArray(int cap) {}
    private Integer[] ks() { if (keys == null) keys = m.keySet().toArray(new Integer[0]); return keys; }
    public void append(int k, Object v) { put(k, v); }
    public void clear() { m.clear(); keys = null; }
    public SparseArray clone() { SparseArray c = new SparseArray(); c.m.putAll(m); return c; }
    public void delete(int k) { m.remove(k); keys = null; }
    public Object get(int k) { return m.get(k); }
    public Object get(int k, Object d) { Object v = m.get(k); return v == null && !m.containsKey(k) ? d : v; }
    public int indexOfKey(int k) { int i = java.util.Arrays.binarySearch(ks(), k); return i < 0 ? -1 : i; }
    public int indexOfValue(Object v) { Integer[] a = ks(); for (int i = 0; i < a.length; i++) if (m.get(a[i]) == v) return i; return -1; }
    public int keyAt(int i) { return ks()[i]; }
    public void put(int k, Object v) { if (!m.containsKey(k)) keys = null; m.put(k, v); }
    public void remove(int k) { delete(k); }
    public void removeAt(int i) { delete(ks()[i]); }
    public void setValueAt(int i, Object v) { m.put(ks()[i], v); }
    public int size() { return m.size(); }
    public Object valueAt(int i) { return m.get(ks()[i]); }
    public boolean contains(int k) { return m.containsKey(k); }
}
