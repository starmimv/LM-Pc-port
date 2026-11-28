package android.app;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class NotificationManager {
    public NotificationManager() {}
    public boolean areNotificationsEnabled() { return false; }
    public void cancel(int p0) {  }
    public void cancel(java.lang.String p0, int p1) {  }
    public void cancelAll() {  }
    public void createNotificationChannel(android.app.NotificationChannel p0) {  }
    public void createNotificationChannelGroup(android.app.NotificationChannelGroup p0) {  }
    public void createNotificationChannelGroups(java.util.List p0) {  }
    public void createNotificationChannels(java.util.List p0) {  }
    public void deleteNotificationChannel(java.lang.String p0) {  }
    public void deleteNotificationChannelGroup(java.lang.String p0) {  }
    public android.service.notification.StatusBarNotification[] getActiveNotifications() { return null; }
    public int getImportance() { return 0; }
    public android.app.NotificationChannel getNotificationChannel(java.lang.String p0) { return null; }
    public android.app.NotificationChannel getNotificationChannel(java.lang.String p0, java.lang.String p1) { return null; }
    public android.app.NotificationChannelGroup getNotificationChannelGroup(java.lang.String p0) { return null; }
    public java.util.List getNotificationChannelGroups() { return null; }
    public java.util.List getNotificationChannels() { return null; }
    public void notify(int p0, android.app.Notification p1) {  }
    public void notify(java.lang.String p0, int p1, android.app.Notification p2) {  }
}
