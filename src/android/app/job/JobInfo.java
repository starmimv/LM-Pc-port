package android.app.job;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class JobInfo {
    public JobInfo() {}
    public android.os.PersistableBundle getExtras() { return null; }
    public int getId() { return 0; }
    public android.content.ComponentName getService() { return null; }
    public static class Builder {
        public Builder() {}
        public Builder(int p0, android.content.ComponentName p1) {}
        public android.app.job.JobInfo.Builder addTriggerContentUri(android.app.job.JobInfo.TriggerContentUri p0) { return this; }
        public android.app.job.JobInfo build() { return desktop.Env.newStub(android.app.job.JobInfo.class); }
        public android.app.job.JobInfo.Builder setBackoffCriteria(long p0, int p1) { return this; }
        public android.app.job.JobInfo.Builder setExpedited(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setExtras(android.os.PersistableBundle p0) { return this; }
        public android.app.job.JobInfo.Builder setImportantWhileForeground(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setMinimumLatency(long p0) { return this; }
        public android.app.job.JobInfo.Builder setOverrideDeadline(long p0) { return this; }
        public android.app.job.JobInfo.Builder setPersisted(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiredNetwork(android.net.NetworkRequest p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiredNetworkType(int p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiresBatteryNotLow(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiresCharging(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiresDeviceIdle(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setRequiresStorageNotLow(boolean p0) { return this; }
        public android.app.job.JobInfo.Builder setTriggerContentMaxDelay(long p0) { return this; }
        public android.app.job.JobInfo.Builder setTriggerContentUpdateDelay(long p0) { return this; }
    }
    public static class TriggerContentUri {
        public TriggerContentUri() {}
        public TriggerContentUri(android.net.Uri p0, int p1) {}
    }
}
