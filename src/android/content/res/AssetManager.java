package android.content.res;
import java.io.*;
public class AssetManager {
    public AssetManager() {}
    private File f(String p) { File m = desktop.Mods.assetOverride(p); return m != null ? m : new File(desktop.Env.assets, p); }
    public InputStream open(String p) throws IOException {
        File f = f(p);
        if (!f.exists()) throw new FileNotFoundException("asset: " + p);
        return new BufferedInputStream(new FileInputStream(f));
    }
    public InputStream open(String p, int mode) throws IOException { return open(p); }
    public AssetFileDescriptor openFd(String p) throws IOException { return new AssetFileDescriptor(f(p)); }
    public XmlResourceParser openXmlResourceParser(String p) throws IOException { return null; }
    public String[] list(String p) throws IOException { String[] l = f(p).list(); return l == null ? new String[0] : l; }
}
