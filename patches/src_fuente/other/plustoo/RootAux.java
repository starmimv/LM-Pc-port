package other.plustoo;

/** Version de escritorio: sin deteccion de root ni de bloqueo de anuncios. */
public class RootAux {
    public static final String BINARY_SU = "su";
    public static final String[] pathsThatShouldNotBeWrtiable = new String[0];
    public static final String[] suPaths = new String[0];
    private RootAux() throws InstantiationException {}
    public static boolean isAdBlocked() { return false; }
    public static int isRooted() { return 0; }
    public static void resetAdWait() {}
    public static void showAdWait() {}
}
