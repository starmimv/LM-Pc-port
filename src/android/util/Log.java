package android.util;
public class Log {
    public Log() {}
    public static int d(String t, String m) { System.out.println("D/" + t + ": " + m); return 0; }
    public static int e(String t, String m) { System.err.println("E/" + t + ": " + m); return 0; }
    public static int i(String t, String m) { System.out.println("I/" + t + ": " + m); return 0; }
    public static int w(String t, String m) { System.out.println("W/" + t + ": " + m); return 0; }
    public static String getStackTraceString(Throwable t) {
        java.io.StringWriter sw = new java.io.StringWriter(); t.printStackTrace(new java.io.PrintWriter(sw)); return sw.toString();
    }
}
