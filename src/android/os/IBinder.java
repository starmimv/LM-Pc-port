package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public interface IBinder {
    default java.lang.String getInterfaceDescriptor() { return null; }
    default void linkToDeath(android.os.IBinder.DeathRecipient p0, int p1) {  }
    default android.os.IInterface queryLocalInterface(java.lang.String p0) { return null; }
    default boolean transact(int p0, android.os.Parcel p1, android.os.Parcel p2, int p3) { return false; }
    default boolean unlinkToDeath(android.os.IBinder.DeathRecipient p0, int p1) { return false; }
    public static interface DeathRecipient {
    }
}
