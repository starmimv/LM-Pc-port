package android.app;
// STUB generado por gen_stubs.py (sustituto de Android para la JVM de escritorio)
public class RemoteInput {
    public RemoteInput() {}
    public static void addDataResultToIntent(android.app.RemoteInput p0, android.content.Intent p1, java.util.Map p2) {  }
    public static void addResultsToIntent(android.app.RemoteInput[] p0, android.content.Intent p1, android.os.Bundle p2) {  }
    public boolean getAllowFreeFormInput() { return false; }
    public java.util.Set getAllowedDataTypes() { return null; }
    public java.lang.CharSequence[] getChoices() { return null; }
    public static java.util.Map getDataResultsFromIntent(android.content.Intent p0, java.lang.String p1) { return null; }
    public int getEditChoicesBeforeSending() { return 0; }
    public android.os.Bundle getExtras() { return null; }
    public java.lang.CharSequence getLabel() { return null; }
    public java.lang.String getResultKey() { return null; }
    public static android.os.Bundle getResultsFromIntent(android.content.Intent p0) { return null; }
    public static int getResultsSource(android.content.Intent p0) { return 0; }
    public static void setResultsSource(android.content.Intent p0, int p1) {  }
    public static class Builder {
        public Builder() {}
        public Builder(java.lang.String p0) {}
        public android.app.RemoteInput.Builder addExtras(android.os.Bundle p0) { return this; }
        public android.app.RemoteInput build() { return desktop.Env.newStub(android.app.RemoteInput.class); }
        public android.app.RemoteInput.Builder setAllowDataType(java.lang.String p0, boolean p1) { return this; }
        public android.app.RemoteInput.Builder setAllowFreeFormInput(boolean p0) { return this; }
        public android.app.RemoteInput.Builder setChoices(java.lang.CharSequence[] p0) { return this; }
        public android.app.RemoteInput.Builder setEditChoicesBeforeSending(int p0) { return this; }
        public android.app.RemoteInput.Builder setLabel(java.lang.CharSequence p0) { return this; }
    }
}
