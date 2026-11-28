package android.database;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface Cursor {
    default void close() {  }
    default byte[] getBlob(int p0) { return null; }
    default int getColumnCount() { return 0; }
    default int getColumnIndex(java.lang.String p0) { return 0; }
    default int getColumnIndexOrThrow(java.lang.String p0) { return 0; }
    default java.lang.String[] getColumnNames() { return null; }
    default int getCount() { return 0; }
    default double getDouble(int p0) { return 0; }
    default android.os.Bundle getExtras() { return null; }
    default float getFloat(int p0) { return 0; }
    default int getInt(int p0) { return 0; }
    default long getLong(int p0) { return 0; }
    default int getPosition() { return 0; }
    default short getShort(int p0) { return 0; }
    default java.lang.String getString(int p0) { return null; }
    default int getType(int p0) { return 0; }
    default boolean isClosed() { return false; }
    default boolean isNull(int p0) { return false; }
    default boolean moveToFirst() { return false; }
    default boolean moveToNext() { return false; }
    default boolean moveToPosition(int p0) { return false; }
    default void registerContentObserver(android.database.ContentObserver p0) {  }
    default void registerDataSetObserver(android.database.DataSetObserver p0) {  }
    default boolean requery() { return false; }
    default void unregisterContentObserver(android.database.ContentObserver p0) {  }
    default void unregisterDataSetObserver(android.database.DataSetObserver p0) {  }
}
