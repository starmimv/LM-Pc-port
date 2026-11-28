package android.content.pm;

/** Firma "original" del juego: en PC no hay firma de APK, así que se devuelve la que el juego espera. */
public class Signature {
    public Signature() {}
    public Signature(byte[] b) {}
    public boolean equals(Object o) { return o instanceof Signature; }
    public int hashCode() { return -465869983; }
    public byte[] toByteArray() { return new byte[0]; }
}
