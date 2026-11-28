package android.content.pm;
public class PackageInfo {
    public int versionCode = desktop.Env.versionCode;
    public String versionName = desktop.Env.versionName;
    public Signature[] signatures = { new Signature(new byte[0]) };
    public ApplicationInfo applicationInfo = new ApplicationInfo();
    public PackageInfo() {}
}
