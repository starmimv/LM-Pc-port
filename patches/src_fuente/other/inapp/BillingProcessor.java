package other.inapp;

/** Version de escritorio: sin Google Play Billing. */
public class BillingProcessor {
    public interface IBillingHandler {
        void onBillingDisconnected();
        void onBillingError();
        void onBillingRestoredPurshases();
        void onBillingRetrievedSkus();
        void onProductPending();
        void onProductPurchased();
    }
    public static boolean iniciouBilling = false;
    private SkuDetails sku = new SkuDetails();
    public BillingProcessor(android.content.Context c, IBillingHandler h) {}
    public void deletePurchase(com.android.billingclient.api.Purchase p) {}
    public SkuDetails getSkuDetails() { return sku; }
    public void initialize() {}
    /** Version personal para PC: el "premium" viene desbloqueado (sin anuncios, skins y opciones habilitadas). */
    public boolean isPurchased() { return desktop.Config.getBool("juego.premium", true); }
    public void purchase(android.app.Activity a) {}
    public void queryPurshase() {}
    public void queryPurshaseLightResp(java.util.List<com.android.billingclient.api.Purchase> l) {}
    public void queryPurshaseResp(java.util.List<com.android.billingclient.api.PurchaseHistoryRecord> l) {}
    public void release() {}
    public void setSkuDetails(SkuDetails s) { sku = s; }
}
