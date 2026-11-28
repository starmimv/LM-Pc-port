package other.natives;

/**
 * Version de escritorio: no hay anuncios, pero los "videos con recompensa" (ruleta, lucky, monedas...) se dan al instante,
 * como si se hubieran visto completos. Asi todos esos botones quedan activos.
 */
public class AdImpl implements com.fsilva.marcelo.lostminer.menus.ads.AdInterface {
    public boolean force_pref_video, iniciou = true, madousalvar_passo1, madousalvar_passo2, mandoumostrar, ready_to_load;
    public int toshow;
    private float espera = -1f;
    private boolean ajustado;
    /** Monedas por video (el juego usa 16 por defecto). Se puede cambiar con -Dlm.monedas=N */
    private static int monedas() { return desktop.Config.getInt("juego.monedas_por_video", 10); }
    private static boolean gratis() { return desktop.Config.getBool("juego.videos_gratis", true); }

    public AdImpl(android.app.Activity a) {}
    public void askUserConsent() {}
    public void blitDebug(com.threed.jpct.FrameBuffer f) {}
    public void force_pref_video() {}
    public boolean hasDisponibel(int i) { return gratis() && i == com.fsilva.marcelo.lostminer.menus.ads.AdControl.REWVIDEO; }
    public boolean hasnet() { return desktop.Config.getBool("juego.hasnet", false); }
    public void init() {}
    public boolean madousalvar() { return false; }
    public boolean mandoumostrar() { return false; }
    public void onDestroy() {}
    public void onResume() {}
    public void refreshNotLoadeds() {}
    public void showInspector() {}
    public boolean showRevogueButtonUC() { return false; }

    public void showAD(int i) {
        if (gratis() && i == com.fsilva.marcelo.lostminer.menus.ads.AdControl.REWVIDEO && espera < 0) espera = 0.35f;   // "video" instantaneo
    }

    /** Se llama una vez por cuadro desde el hilo de dibujo del juego. */
    public void processa(float dt) {
        if (!ajustado) {
            ajustado = true;
            try { com.fsilva.marcelo.lostminer.menus.adsaux.AdControlEspecial.QuantosCoinsPorVideo = monedas(); } catch (Throwable t) { }
        }
        if (espera < 0) return;
        espera -= dt > 0 && dt < 5 ? dt : 0.016f;
        if (espera > 0) return;
        espera = -1f;
        try {
            com.fsilva.marcelo.lostminer.utils.ClassContainer.renderer.respostaRewVideo(true);
            com.fsilva.marcelo.lostminer.menus.offgame.ScreenSkinChooseNew.respostaRewVideo(true);
        } catch (Throwable t) { t.printStackTrace(); }
    }
}
