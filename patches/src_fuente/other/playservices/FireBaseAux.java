package other.playservices;

/** Version de escritorio: sin Firebase. Devuelve los valores por defecto del juego. */
public class FireBaseAux {
    public static boolean isAndroidGo = false;
    private static final String DEF_CODE = "c3R1bjoxNDQuMTI2LjI0OS4xNDE6MzQ3OCBzdHVuOnN0dW4ubC5nb29nbGUuY29tOjE5MzAyIHN0dW46c3AtdHVybjEueGlyc3lzLmNvbSBtSzZzYkRDQUliWGQ4OG0yTG1EMEhkWXJTeFMzREJDRXVmcHZOQlgwZXdubHExQmxyVjBHeTdwek9VNTBlTHZDQUFBQUFHQXU2Ymx6YldabVpYSnlaV2x5WVE9PSA2ZTI2OTliMi03MjM4LTExZWItYmYzMy0wMjQyYWMxMjAwMDQgdHVybjoxNDQuMTI2LjI0OS4xNDE6MzQ3OCB0dXJuOnNwLXR1cm4xLnhpcnN5cy5jb206ODA_dHJhbnNwb3J0PXVkcCB0dXJuOnNwLXR1cm4xLnhpcnN5cy5jb206MzQ3OD90cmFuc3BvcnQ9dWRwIHR1cm46c3AtdHVybjEueGlyc3lzLmNvbTo4MD90cmFuc3BvcnQ9dGNwIHR1cm46c3AtdHVybjEueGlyc3lzLmNvbTozNDc4P3RyYW5zcG9ydD10Y3AgdHVybnM6c3AtdHVybjEueGlyc3lzLmNvbTo0NDM_dHJhbnNwb3J0PXRjcCB0dXJuczpzcC10dXJuMS54aXJzeXMuY29tOjUzNDk_dHJhbnNwb3J0PXRjcA";
    public FireBaseAux() {}
    public static void caughtException(Throwable t) { t.printStackTrace(); }
    public static boolean enableANR(int i) { return false; }
    public static void free() {}
    public static String getAdConfig() { return "22201111130"; }
    public static int getCheckLvl() { return 0; }
    public static String getIp() { return ""; }
    public static String getStringStuns() {
        try { return new String(other.plus.Base64.decodeWebSafe(DEF_CODE)); } catch (Throwable t) { return ""; }
    }
    public static boolean showAdForRemote() { return false; }
}
