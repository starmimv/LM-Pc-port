package other.playservices;

import android.content.Intent;

/** Version de escritorio: sin Google Play Games. */
public class PlayServicesAux {
    public static int RC_LB = 9004;
    public static int RC_SIGN_IN = 9001;
    public static final int RESULT_RECONNECT_REQUIRED = 10001;
    public com.fsilva.marcelo.lostminer.LostMiner ativ;
    public boolean connected;
    public boolean mExplicitSignOut;
    public PlayServicesAux() {}
    public boolean conectadoGS() { return false; }
    public void exit() {}
    public String getMyName() { return "Player"; }
    public void goToPrivacy() {}
    public void goToUser() {}
    public void init(com.fsilva.marcelo.lostminer.LostMiner a) { ativ = a; }
    public void loginFora() {}
    public void onActivityResult(int a, int b, Intent c) {}
    public void onDestroy() {}
    public void onNewIntent(Intent i) {}
    public void onPause() {}
    public void onRequestPermissionsResult(int a, String[] b, int[] c) {}
    public void onRestart() {}
    public void onResume() {}
    public void onStart() {}
    public void onStop() {}
    public void reconect() {}
    public void resultOk(Intent i) {}
    public void showLeaderBoard(String s) {}
    public void signIn() {}
    public void signInError() {}
    public void signOut() {}
    public void submitScore(String s, long l) {}
}
