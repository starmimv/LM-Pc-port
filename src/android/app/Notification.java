package android.app;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class Notification {
    public Notification() {}
    public static android.media.AudioAttributes AUDIO_ATTRIBUTES_DEFAULT;
    public static android.os.Parcelable.Creator CREATOR;
    public android.app.Notification.Action[] actions;
    public android.media.AudioAttributes audioAttributes;
    public int audioStreamType;
    public android.widget.RemoteViews bigContentView;
    public java.lang.String category;
    public int color;
    public android.app.PendingIntent contentIntent;
    public android.widget.RemoteViews contentView;
    public int defaults;
    public android.app.PendingIntent deleteIntent;
    public android.os.Bundle extras;
    public int flags;
    public android.app.PendingIntent fullScreenIntent;
    public android.widget.RemoteViews headsUpContentView;
    public int icon;
    public int iconLevel;
    public android.graphics.Bitmap largeIcon;
    public int ledARGB;
    public int ledOffMS;
    public int ledOnMS;
    public int number;
    public int priority;
    public android.app.Notification publicVersion;
    public android.net.Uri sound;
    public java.lang.CharSequence tickerText;
    public long[] vibrate;
    public int visibility;
    public long when;
    public boolean getAllowSystemGeneratedContextualActions() { return false; }
    public int getBadgeIconType() { return 0; }
    public android.app.Notification.BubbleMetadata getBubbleMetadata() { return null; }
    public java.lang.String getChannelId() { return null; }
    public java.lang.String getGroup() { return null; }
    public int getGroupAlertBehavior() { return 0; }
    public android.content.LocusId getLocusId() { return null; }
    public java.lang.CharSequence getSettingsText() { return null; }
    public java.lang.String getShortcutId() { return null; }
    public android.graphics.drawable.Icon getSmallIcon() { return null; }
    public java.lang.String getSortKey() { return null; }
    public long getTimeoutAfter() { return 0; }
    public void writeToParcel(android.os.Parcel p0, int p1) {  }
    public static class Action {
        public Action() {}
        public android.app.PendingIntent actionIntent;
        public int icon;
        public java.lang.CharSequence title;
        public boolean getAllowGeneratedReplies() { return false; }
        public android.os.Bundle getExtras() { return null; }
        public android.graphics.drawable.Icon getIcon() { return null; }
        public android.app.RemoteInput[] getRemoteInputs() { return null; }
        public int getSemanticAction() { return 0; }
        public boolean isContextual() { return false; }
        public static class Builder {
            public Builder() {}
            public Builder(int p0, java.lang.CharSequence p1, android.app.PendingIntent p2) {}
            public Builder(android.graphics.drawable.Icon p0, java.lang.CharSequence p1, android.app.PendingIntent p2) {}
            public android.app.Notification.Action.Builder addExtras(android.os.Bundle p0) { return this; }
            public android.app.Notification.Action.Builder addRemoteInput(android.app.RemoteInput p0) { return this; }
            public android.app.Notification.Action build() { return desktop.Env.newStub(android.app.Notification.Action.class); }
            public android.app.Notification.Action.Builder setAllowGeneratedReplies(boolean p0) { return this; }
            public android.app.Notification.Action.Builder setContextual(boolean p0) { return this; }
            public android.app.Notification.Action.Builder setSemanticAction(int p0) { return this; }
        }
    }
    public static class BigPictureStyle {
        public BigPictureStyle() {}
        public BigPictureStyle(android.app.Notification.Builder p0) {}
        public android.app.Notification.BigPictureStyle bigLargeIcon(android.graphics.Bitmap p0) { return this; }
        public android.app.Notification.BigPictureStyle bigLargeIcon(android.graphics.drawable.Icon p0) { return this; }
        public android.app.Notification.BigPictureStyle bigPicture(android.graphics.Bitmap p0) { return this; }
        public android.app.Notification.BigPictureStyle bigPicture(android.graphics.drawable.Icon p0) { return this; }
        public android.app.Notification.BigPictureStyle setBigContentTitle(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.BigPictureStyle setContentDescription(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.BigPictureStyle setSummaryText(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.BigPictureStyle showBigPictureWhenCollapsed(boolean p0) { return this; }
    }
    public static class BigTextStyle {
        public BigTextStyle() {}
        public BigTextStyle(android.app.Notification.Builder p0) {}
        public android.app.Notification.BigTextStyle bigText(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.BigTextStyle setBigContentTitle(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.BigTextStyle setSummaryText(java.lang.CharSequence p0) { return this; }
    }
    public static class BubbleMetadata {
        public BubbleMetadata() {}
        public boolean getAutoExpandBubble() { return false; }
        public android.app.PendingIntent getDeleteIntent() { return null; }
        public int getDesiredHeight() { return 0; }
        public int getDesiredHeightResId() { return 0; }
        public android.graphics.drawable.Icon getIcon() { return null; }
        public android.app.PendingIntent getIntent() { return null; }
        public java.lang.String getShortcutId() { return null; }
        public boolean isNotificationSuppressed() { return false; }
        public static class Builder {
            public Builder() {}
            public Builder(android.app.PendingIntent p0, android.graphics.drawable.Icon p1) {}
            public Builder(java.lang.String p0) {}
            public android.app.Notification.BubbleMetadata build() { return desktop.Env.newStub(android.app.Notification.BubbleMetadata.class); }
            public android.app.Notification.BubbleMetadata.Builder setAutoExpandBubble(boolean p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setDeleteIntent(android.app.PendingIntent p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setDesiredHeight(int p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setDesiredHeightResId(int p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setIcon(android.graphics.drawable.Icon p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setIntent(android.app.PendingIntent p0) { return this; }
            public android.app.Notification.BubbleMetadata.Builder setSuppressNotification(boolean p0) { return this; }
        }
    }
    public static class Builder {
        public Builder() {}
        public Builder(android.content.Context p0) {}
        public Builder(android.content.Context p0, java.lang.String p1) {}
        public android.app.Notification.Builder addAction(int p0, java.lang.CharSequence p1, android.app.PendingIntent p2) { return this; }
        public android.app.Notification.Builder addAction(android.app.Notification.Action p0) { return this; }
        public android.app.Notification.Builder addPerson(android.app.Person p0) { return this; }
        public android.app.Notification.Builder addPerson(java.lang.String p0) { return this; }
        public android.app.Notification build() { return desktop.Env.newStub(android.app.Notification.class); }
        public android.widget.RemoteViews createBigContentView() { return null; }
        public android.widget.RemoteViews createContentView() { return null; }
        public android.widget.RemoteViews createHeadsUpContentView() { return null; }
        public android.app.Notification getNotification() { return null; }
        public static android.app.Notification.Builder recoverBuilder(android.content.Context p0, android.app.Notification p1) { return null; }
        public android.app.Notification.Builder setAllowSystemGeneratedContextualActions(boolean p0) { return this; }
        public android.app.Notification.Builder setAutoCancel(boolean p0) { return this; }
        public android.app.Notification.Builder setBadgeIconType(int p0) { return this; }
        public android.app.Notification.Builder setBubbleMetadata(android.app.Notification.BubbleMetadata p0) { return this; }
        public android.app.Notification.Builder setCategory(java.lang.String p0) { return this; }
        public android.app.Notification.Builder setChannelId(java.lang.String p0) { return this; }
        public android.app.Notification.Builder setColor(int p0) { return this; }
        public android.app.Notification.Builder setColorized(boolean p0) { return this; }
        public android.app.Notification.Builder setContent(android.widget.RemoteViews p0) { return this; }
        public android.app.Notification.Builder setContentInfo(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.Builder setContentIntent(android.app.PendingIntent p0) { return this; }
        public android.app.Notification.Builder setContentText(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.Builder setContentTitle(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.Builder setCustomBigContentView(android.widget.RemoteViews p0) { return this; }
        public android.app.Notification.Builder setCustomContentView(android.widget.RemoteViews p0) { return this; }
        public android.app.Notification.Builder setCustomHeadsUpContentView(android.widget.RemoteViews p0) { return this; }
        public android.app.Notification.Builder setDefaults(int p0) { return this; }
        public android.app.Notification.Builder setDeleteIntent(android.app.PendingIntent p0) { return this; }
        public android.app.Notification.Builder setExtras(android.os.Bundle p0) { return this; }
        public android.app.Notification.Builder setFullScreenIntent(android.app.PendingIntent p0, boolean p1) { return this; }
        public android.app.Notification.Builder setGroup(java.lang.String p0) { return this; }
        public android.app.Notification.Builder setGroupAlertBehavior(int p0) { return this; }
        public android.app.Notification.Builder setGroupSummary(boolean p0) { return this; }
        public android.app.Notification.Builder setLargeIcon(android.graphics.Bitmap p0) { return this; }
        public android.app.Notification.Builder setLights(int p0, int p1, int p2) { return this; }
        public android.app.Notification.Builder setLocalOnly(boolean p0) { return this; }
        public android.app.Notification.Builder setLocusId(android.content.LocusId p0) { return this; }
        public android.app.Notification.Builder setNumber(int p0) { return this; }
        public android.app.Notification.Builder setOngoing(boolean p0) { return this; }
        public android.app.Notification.Builder setOnlyAlertOnce(boolean p0) { return this; }
        public android.app.Notification.Builder setPriority(int p0) { return this; }
        public android.app.Notification.Builder setProgress(int p0, int p1, boolean p2) { return this; }
        public android.app.Notification.Builder setPublicVersion(android.app.Notification p0) { return this; }
        public android.app.Notification.Builder setRemoteInputHistory(java.lang.CharSequence[] p0) { return this; }
        public android.app.Notification.Builder setSettingsText(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.Builder setShortcutId(java.lang.String p0) { return this; }
        public android.app.Notification.Builder setShowWhen(boolean p0) { return this; }
        public android.app.Notification.Builder setSmallIcon(int p0) { return this; }
        public android.app.Notification.Builder setSmallIcon(int p0, int p1) { return this; }
        public android.app.Notification.Builder setSmallIcon(android.graphics.drawable.Icon p0) { return this; }
        public android.app.Notification.Builder setSortKey(java.lang.String p0) { return this; }
        public android.app.Notification.Builder setSound(android.net.Uri p0) { return this; }
        public android.app.Notification.Builder setSound(android.net.Uri p0, int p1) { return this; }
        public android.app.Notification.Builder setSound(android.net.Uri p0, android.media.AudioAttributes p1) { return this; }
        public android.app.Notification.Builder setStyle(android.app.Notification.Style p0) { return this; }
        public android.app.Notification.Builder setSubText(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.Builder setTicker(java.lang.CharSequence p0, android.widget.RemoteViews p1) { return this; }
        public android.app.Notification.Builder setTimeoutAfter(long p0) { return this; }
        public android.app.Notification.Builder setUsesChronometer(boolean p0) { return this; }
        public android.app.Notification.Builder setVibrate(long[] p0) { return this; }
        public android.app.Notification.Builder setVisibility(int p0) { return this; }
        public android.app.Notification.Builder setWhen(long p0) { return this; }
    }
    public static class DecoratedCustomViewStyle {
        public DecoratedCustomViewStyle() {}
    }
    public static class DecoratedMediaCustomViewStyle {
        public DecoratedMediaCustomViewStyle() {}
    }
    public static class InboxStyle {
        public InboxStyle() {}
        public InboxStyle(android.app.Notification.Builder p0) {}
        public android.app.Notification.InboxStyle addLine(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.InboxStyle setBigContentTitle(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.InboxStyle setSummaryText(java.lang.CharSequence p0) { return this; }
    }
    public static class MediaStyle {
        public MediaStyle() {}
        public android.app.Notification.MediaStyle setMediaSession(android.media.session.MediaSession.Token p0) { return this; }
        public android.app.Notification.MediaStyle setShowActionsInCompactView(int[] p0) { return this; }
    }
    public static class MessagingStyle {
        public MessagingStyle() {}
        public MessagingStyle(android.app.Person p0) {}
        public MessagingStyle(java.lang.CharSequence p0) {}
        public android.app.Notification.MessagingStyle addHistoricMessage(android.app.Notification.MessagingStyle.Message p0) { return this; }
        public android.app.Notification.MessagingStyle addMessage(android.app.Notification.MessagingStyle.Message p0) { return this; }
        public void setBuilder(android.app.Notification.Builder p0) {  }
        public android.app.Notification.MessagingStyle setConversationTitle(java.lang.CharSequence p0) { return this; }
        public android.app.Notification.MessagingStyle setGroupConversation(boolean p0) { return this; }
        public static class Message {
            public Message() {}
            public Message(java.lang.CharSequence p0, long p1, android.app.Person p2) {}
            public Message(java.lang.CharSequence p0, long p1, java.lang.CharSequence p2) {}
            public android.app.Notification.MessagingStyle.Message setData(java.lang.String p0, android.net.Uri p1) { return this; }
        }
    }
    public static class Style {
        public Style() {}
    }
}
