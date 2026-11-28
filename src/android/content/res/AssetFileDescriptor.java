package android.content.res;
import java.io.*;
public class AssetFileDescriptor {
    private final RandomAccessFile raf; private final long len; private final File file;
    public AssetFileDescriptor() { raf = null; len = 0; file = null; }
    public AssetFileDescriptor(File f) throws IOException { raf = new RandomAccessFile(f, "r"); len = f.length(); file = f; }
    public void close() { try { if (raf != null) raf.close(); } catch (IOException e) {} }
    public FileDescriptor getFileDescriptor() { try { return raf == null ? null : raf.getFD(); } catch (IOException e) { return null; } }
    public long getLength() { return len; }
    public long getStartOffset() { return 0; }
    public java.io.File getFile() { return file; }
    /** Lee todo el contenido (para reproductores que decodifican en memoria). */
    public byte[] readAll() throws IOException { if (file == null) return new byte[0]; return java.nio.file.Files.readAllBytes(file.toPath()); }
}
