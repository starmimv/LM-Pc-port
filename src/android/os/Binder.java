package android.os;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Binder {
    public Binder() {}
    public void adjustVolume(int p0, int p1, java.lang.String p2) {  }
    public android.os.Bundle areNotificationsEnabled(android.os.Bundle p0) { return null; }
    public void attachInterface(android.os.IInterface p0, java.lang.String p1) {  }
    public void beginAdUnitExposure(java.lang.String p0, long p1) {  }
    public void broadcastInvalidation(int p0, java.lang.String[] p1) {  }
    public void cancel() {  }
    public void cancelNotification(android.os.Bundle p0) {  }
    public static long clearCallingIdentity() { return 0; }
    public void clearConditionalUserProperty(java.lang.String p0, java.lang.String p1, android.os.Bundle p2) {  }
    public void clearMeasurementEnabled(long p0) {  }
    public void endAdUnitExposure(java.lang.String p0, long p1) {  }
    public void extraCallback(java.lang.String p0, android.os.Bundle p1) {  }
    public android.os.Bundle extraCallbackWithResult(java.lang.String p0, android.os.Bundle p1) { return null; }
    public android.os.Bundle extraCommand(java.lang.String p0, android.os.Bundle p1) { return null; }
    public android.os.Bundle extraCommand(java.lang.String p0, android.os.Bundle p1, android.os.IBinder p2) { return null; }
    public void fastForward() {  }
    public static void flushPendingCommands() {  }
    public android.os.Bundle getActiveNotifications() { return null; }
    public static int getCallingPid() { return 0; }
    public static int getCallingUid() { return 0; }
    public android.os.Bundle getExtras() { return null; }
    public long getFlags() { return 0; }
    public java.lang.String getInterfaceDescriptor() { return null; }
    public android.app.PendingIntent getLaunchPendingIntent() { return null; }
    public java.lang.String getPackageName() { return null; }
    public java.util.List getQueue() { return null; }
    public java.lang.CharSequence getQueueTitle() { return null; }
    public int getRatingType() { return 0; }
    public int getRepeatMode() { return 0; }
    public int getShuffleMode() { return 0; }
    public android.os.Bundle getSmallIconBitmap() { return null; }
    public int getSmallIconId() { return 0; }
    public java.lang.String getTag() { return null; }
    public void initForTests(java.util.Map p0) {  }
    public boolean isCaptioningEnabled() { return false; }
    public boolean isShuffleModeEnabledRemoved() { return false; }
    public boolean isTransportControlEnabled() { return false; }
    public void logEvent(java.lang.String p0, java.lang.String p1, android.os.Bundle p2, boolean p3, boolean p4, long p5) {  }
    public void next() {  }
    public android.os.Bundle notifyNotificationWithChannel(android.os.Bundle p0) { return null; }
    public void onCaptioningEnabledChanged(boolean p0) {  }
    public void onEvent(java.lang.String p0, android.os.Bundle p1) {  }
    public void onExtraCallback(java.lang.String p0, android.os.Bundle p1) {  }
    public void onExtrasChanged(android.os.Bundle p0) {  }
    public void onFailure(java.lang.String p0) {  }
    public void onInvalidation(java.lang.String[] p0) {  }
    public void onIsPermissionRevocationEnabledForAppResult(boolean p0, boolean p1) {  }
    public void onMessageChannelReady(android.os.Bundle p0) {  }
    public void onNavigationEvent(int p0, android.os.Bundle p1) {  }
    public void onPostInitComplete(int p0, android.os.IBinder p1, android.os.Bundle p2) {  }
    public void onPostMessage(java.lang.String p0, android.os.Bundle p1) {  }
    public void onQueueChanged(java.util.List p0) {  }
    public void onQueueTitleChanged(java.lang.CharSequence p0) {  }
    public void onRelationshipValidationResult(int p0, android.net.Uri p1, boolean p2, android.os.Bundle p3) {  }
    public void onRepeatModeChanged(int p0) {  }
    public void onSessionDestroyed() {  }
    public void onSessionReady() {  }
    public void onShuffleModeChanged(int p0) {  }
    public void onShuffleModeChangedRemoved(boolean p0) {  }
    public void onSuccess() {  }
    public void onSuccess(byte[] p0) {  }
    public boolean onTransact(int p0, android.os.Parcel p1, android.os.Parcel p2, int p3) { return false; }
    public void pause() {  }
    public void play() {  }
    public void playFromMediaId(java.lang.String p0, android.os.Bundle p1) {  }
    public void playFromSearch(java.lang.String p0, android.os.Bundle p1) {  }
    public void playFromUri(android.net.Uri p0, android.os.Bundle p1) {  }
    public void prepare() {  }
    public void prepareFromMediaId(java.lang.String p0, android.os.Bundle p1) {  }
    public void prepareFromSearch(java.lang.String p0, android.os.Bundle p1) {  }
    public void prepareFromUri(android.net.Uri p0, android.os.Bundle p1) {  }
    public void previous() {  }
    public void removeQueueItemAt(int p0) {  }
    public void resetAnalyticsData(long p0) {  }
    public static void restoreCallingIdentity(long p0) {  }
    public void rewind() {  }
    public void seekTo(long p0) {  }
    public void sendCustomAction(java.lang.String p0, android.os.Bundle p1) {  }
    public boolean sendMediaButton(android.view.KeyEvent p0) { return false; }
    public void setCaptioningEnabled(boolean p0) {  }
    public void setConditionalUserProperty(android.os.Bundle p0, long p1) {  }
    public void setConsent(android.os.Bundle p0, long p1) {  }
    public void setConsentThirdParty(android.os.Bundle p0, long p1) {  }
    public void setDataCollectionEnabled(boolean p0) {  }
    public void setDefaultEventParameters(android.os.Bundle p0) {  }
    public void setMeasurementEnabled(boolean p0, long p1) {  }
    public void setMinimumSessionDuration(long p0) {  }
    public void setRepeatMode(int p0) {  }
    public void setSessionTimeoutDuration(long p0) {  }
    public void setShuffleMode(int p0) {  }
    public void setShuffleModeEnabledRemoved(boolean p0) {  }
    public void setUserId(java.lang.String p0, long p1) {  }
    public void setVolumeTo(int p0, int p1, java.lang.String p2) {  }
    public void skipToQueueItem(long p0) {  }
    public void stop() {  }
    public boolean warmup(long p0) { return false; }
    public void zab(int p0) {  }
    public void zbb() {  }
    public void zbc() {  }
    public void zzA() {  }
    public void zzB() {  }
    public void zzB(android.os.Bundle p0) {  }
    public void zzC() {  }
    public void zzE() {  }
    public void zzF() {  }
    public boolean zzG() { return false; }
    public void zzG(boolean p0) {  }
    public boolean zzH() { return false; }
    public void zzI() {  }
    public boolean zzI(android.os.Bundle p0) { return false; }
    public void zzL() {  }
    public void zzL(boolean p0) {  }
    public boolean zzN() { return false; }
    public void zzN(boolean p0) {  }
    public void zzR(java.lang.String p0) {  }
    public void zzT(java.lang.String p0) {  }
    public void zzX() {  }
    public boolean zzY() { return false; }
    public boolean zzZ() { return false; }
    public void zza(android.os.Bundle p0) {  }
    public double zzb() { return 0; }
    public void zzb(int p0, android.os.Bundle p1) {  }
    public void zzb(int p0, java.lang.String p1) {  }
    public void zzb(android.accounts.Account p0) {  }
    public void zzb(android.os.Bundle p0) {  }
    public void zzb(android.os.ParcelFileDescriptor p0) {  }
    public int zzb(java.lang.String p0) { return 0; }
    public void zzb(java.util.List p0) {  }
    public void zzb(boolean p0) {  }
    public void zzb(byte[] p0) {  }
    public int zzc() { return 0; }
    public void zzc(android.os.Bundle p0) {  }
    public void zzc(java.lang.String p0, java.lang.String p1) {  }
    public void zzc(java.lang.String p0, java.lang.String p1, android.os.Bundle p2) {  }
    public void zzc(boolean p0) {  }
    public int zzd() { return 0; }
    public void zzd(int p0) {  }
    public android.os.Bundle zzd(android.os.Bundle p0) { return null; }
    public boolean zzd(java.lang.String p0) { return false; }
    public double zze() { return 0; }
    public void zze(int p0) {  }
    public void zze(int p0, android.os.Bundle p1) {  }
    public void zze(android.content.Intent p0) {  }
    public void zze(android.os.Bundle p0) {  }
    public void zze(android.os.Bundle p0, android.os.Bundle p1) {  }
    public void zze(java.lang.String p0) {  }
    public void zze(java.lang.String p0, java.lang.String p1, android.os.Bundle p2, long p3) {  }
    public float zzf() { return 0; }
    public void zzf(int p0, android.os.Bundle p1) {  }
    public void zzf(android.os.Bundle p0) {  }
    public void zzf(android.os.ParcelFileDescriptor p0) {  }
    public void zzf(java.lang.String p0) {  }
    public void zzf(java.util.List p0) {  }
    public void zzf(boolean p0) {  }
    public float zzg() { return 0; }
    public void zzg(int p0) {  }
    public void zzg(int p0, android.os.Bundle p1) {  }
    public java.util.List zzg(java.lang.String p0, java.lang.String p1, java.lang.String p2) { return null; }
    public void zzg(java.util.List p0) {  }
    public void zzg(boolean p0) {  }
    public float zzh() { return 0; }
    public void zzh(int p0) {  }
    public void zzh(android.os.Bundle p0, android.os.Bundle p1) {  }
    public void zzh(java.lang.String p0) {  }
    public void zzh(java.util.List p0) {  }
    public void zzh(boolean p0) {  }
    public android.os.Bundle zzi() { return null; }
    public void zzi(int p0, android.os.Bundle p1) {  }
    public void zzi(int p0, java.lang.String p1) {  }
    public void zzi(android.os.Bundle p0, android.os.Bundle p1) {  }
    public java.util.List zzi(java.lang.String p0, java.lang.String p1, java.lang.String p2, boolean p3) { return null; }
    public void zzj(int p0) {  }
    public void zzj(int p0, android.os.Bundle p1) {  }
    public void zzj(android.os.Bundle p0, android.os.Bundle p1) {  }
    public java.lang.String zzj(java.lang.String p0) { return null; }
    public java.util.List zzj(java.lang.String p0, java.lang.String p1) { return null; }
    public void zzj(boolean p0) {  }
    public void zzk(android.os.Bundle p0) {  }
    public void zzk(android.os.Bundle p0, android.os.Bundle p1) {  }
    public java.util.Map zzk(java.lang.String p0, java.lang.String p1, boolean p2) { return null; }
    public void zzl(android.os.Bundle p0) {  }
    public void zzl(android.os.Bundle p0, android.os.Bundle p1) {  }
    public void zzl(java.lang.String p0) {  }
    public void zzl(boolean p0) {  }
    public void zzm(android.os.Bundle p0) {  }
    public void zzm(android.os.Bundle p0, android.os.Bundle p1) {  }
    public void zzm(java.lang.String p0) {  }
    public void zzm(java.lang.String p0, java.lang.String p1, android.os.Bundle p2) {  }
    public void zzm(boolean p0) {  }
    public void zzn(int p0, android.os.Bundle p1) {  }
    public void zzn(java.lang.String p0) {  }
    public void zzn(boolean p0) {  }
    public void zzo(int p0, java.lang.String[] p1, int[] p2) {  }
    public void zzo(android.os.Bundle p0) {  }
    public void zzo(java.lang.String p0, java.lang.String p1, android.os.Bundle p2) {  }
    public void zzo(boolean p0) {  }
    public java.lang.String zzp() { return null; }
    public void zzp(android.content.Intent p0) {  }
    public void zzp(android.os.Bundle p0) {  }
    public void zzp(java.lang.String p0) {  }
    public void zzp(boolean p0) {  }
    public java.lang.String zzq() { return null; }
    public void zzq(float p0) {  }
    public void zzq(long p0, java.lang.String p1, java.lang.String p2, java.lang.String p3) {  }
    public void zzq(android.content.Intent p0, int p1) {  }
    public void zzq(android.os.Bundle p0) {  }
    public void zzq(java.lang.String p0) {  }
    public void zzq(java.lang.String p0, java.lang.String p1) {  }
    public java.lang.String zzr() { return null; }
    public void zzr(int p0, java.lang.String p1) {  }
    public void zzr(android.os.Bundle p0) {  }
    public void zzr(java.lang.String p0) {  }
    public java.lang.String zzs() { return null; }
    public boolean zzs(android.os.Bundle p0) { return false; }
    public java.lang.String zzt() { return null; }
    public void zzt(java.lang.String p0) {  }
    public java.lang.String zzu() { return null; }
    public void zzu(int p0, boolean p1) {  }
    public java.util.List zzv() { return null; }
    public void zzw() {  }
    public void zzx() {  }
    public void zzy() {  }
    public void zzz() {  }
    public void zzz(android.os.Bundle p0) {  }
}
