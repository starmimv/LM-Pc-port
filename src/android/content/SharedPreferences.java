package android.content;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface SharedPreferences {
    default boolean contains(java.lang.String p0) { return false; }
    default android.content.SharedPreferences.Editor edit() { return null; }
    default java.util.Map getAll() { return null; }
    default boolean getBoolean(java.lang.String p0, boolean p1) { return false; }
    default float getFloat(java.lang.String p0, float p1) { return 0; }
    default int getInt(java.lang.String p0, int p1) { return 0; }
    default long getLong(java.lang.String p0, long p1) { return 0; }
    default java.lang.String getString(java.lang.String p0, java.lang.String p1) { return null; }
    default java.util.Set getStringSet(java.lang.String p0, java.util.Set p1) { return null; }
    default void registerOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener p0) {  }
    public static interface Editor {
        default void apply() {  }
        default android.content.SharedPreferences.Editor clear() { return null; }
        default boolean commit() { return false; }
        default android.content.SharedPreferences.Editor putBoolean(java.lang.String p0, boolean p1) { return null; }
        default android.content.SharedPreferences.Editor putFloat(java.lang.String p0, float p1) { return null; }
        default android.content.SharedPreferences.Editor putInt(java.lang.String p0, int p1) { return null; }
        default android.content.SharedPreferences.Editor putLong(java.lang.String p0, long p1) { return null; }
        default android.content.SharedPreferences.Editor putString(java.lang.String p0, java.lang.String p1) { return null; }
        default android.content.SharedPreferences.Editor putStringSet(java.lang.String p0, java.util.Set p1) { return null; }
        default android.content.SharedPreferences.Editor remove(java.lang.String p0) { return null; }
    }
    public static interface OnSharedPreferenceChangeListener {
    }
}
