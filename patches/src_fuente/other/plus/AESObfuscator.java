package other.plus;

/** Version de escritorio: la original usa un algoritmo de Bouncy Castle (solo existe en Android). Aqui se ofusca con Base64. */
public class AESObfuscator implements Obfuscator {
    public AESObfuscator(byte[] salt, String applicationId, String deviceId) {}
    public String obfuscate(String original, String key) {
        if (original == null) return null;
        return java.util.Base64.getEncoder().encodeToString(original.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
    public String unobfuscate(String obfuscated, String key) throws ValidationException {
        if (obfuscated == null) return null;
        try { return new String(java.util.Base64.getDecoder().decode(obfuscated), java.nio.charset.StandardCharsets.UTF_8); }
        catch (IllegalArgumentException e) { throw new ValidationException("Invalid input"); }
    }
}
