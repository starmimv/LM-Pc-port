package desktop;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/**
 * Cargador de las clases del juego. Parchea en memoria (sin tocar el APK ni los .jar) los dos metodos que
 * dibujan los controles tactiles para que no hagan nada cuando Mods.hideControls es true.
 */
public class GameLoader extends URLClassLoader {
    static final String TARGET = "com.fsilva.marcelo.lostminer.game.MRenderer";
    static final String OGG = "com.jcraft.oggdecoder.OggDecoder";

    public GameLoader(URL[] urls, ClassLoader parent) { super(urls, parent); }

    static final String FB = "com.threed.jpct.FrameBuffer";
    static final String MENUS = "com.fsilva.marcelo.lostminer.menus.";

    @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
        if (name.equals(FB) || name.startsWith(MENUS)) {
            URL u = findResource(name.replace('.', '/') + ".class");
            if (u == null) throw new ClassNotFoundException(name);
            try (InputStream in = u.openStream()) {
                byte[] raw = in.readAllBytes();
                byte[] b = name.equals(FB) ? patchFrameBuffer(raw) : patchWidget(raw);
                return defineClass(name, b, 0, b.length);
            } catch (IOException e) { throw new ClassNotFoundException(name, e); }
        }
        if (!name.equals(TARGET) && !name.equals(OGG)) return super.findClass(name);
        URL u = findResource(name.replace('.', '/') + ".class");
        if (u == null) throw new ClassNotFoundException(name);
        try (InputStream in = u.openStream()) {
            byte[] raw = in.readAllBytes();
            byte[] b = name.equals(TARGET) ? patch(raw) : patchOgg(raw);
            return defineClass(name, b, 0, b.length);
        } catch (IOException e) { throw new ClassNotFoundException(name, e); }
    }

    /** Inserta al inicio de blitControls/blitControlsBotoes: if (Mods.hideControls) return; */
    public static byte[] patch(byte[] cls) {
        ClassReader cr = new ClassReader(cls);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, d, sig, ex);
                if ((n.equals("blitControls") || n.equals("blitControlsBotoes")) && d.equals("(Lcom/threed/jpct/FrameBuffer;)V")) {
                    return new MethodVisitor(Opcodes.ASM9, mv) {
                        @Override public void visitCode() {
                            super.visitCode();
                            Label go = new Label();
                            super.visitFieldInsn(Opcodes.GETSTATIC, "desktop/Mods", "hideControls", "Z");
                            super.visitJumpInsn(Opcodes.IFEQ, go);
                            super.visitInsn(Opcodes.RETURN);
                            super.visitLabel(go);
                            super.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
                        }
                    };
                }
                return mv;
            }
        }, 0);
        return cw.toByteArray();
    }

    /**
     * El decodificador de OGG del juego crea un ByteBuffer.allocateDirect y despues el juego le llama array(), cosa que en
     * Android funciona pero en Java normal tira UnsupportedOperationException (y no se cargaba ningun sonido).
     * Se cambia allocateDirect por allocate (buffer comun con array()).
     */
    public static byte[] patchOgg(byte[] cls) {
        ClassReader cr = new ClassReader(cls);
        ClassWriter cw = new ClassWriter(0);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, d, sig, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitMethodInsn(int op, String owner, String mn, String md, boolean itf) {
                        if (op == Opcodes.INVOKESTATIC && owner.equals("java/nio/ByteBuffer") && mn.equals("allocateDirect")) mn = "allocate";
                        super.visitMethodInsn(op, owner, mn, md, itf);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
    }

    /** FrameBuffer.blit(...): avisa a Nav el rectangulo de destino (para saber donde esta cada boton). */
    public static byte[] patchFrameBuffer(byte[] cls) {
        ClassReader cr = new ClassReader(cls);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, d, sig, ex);
                if ((acc & Opcodes.ACC_STATIC) != 0 || !n.equals("blit")) return mv;
                final int[] loc;   // locales: destX, destY, destW, destH
                if (d.startsWith("(Lcom/threed/jpct/Texture;FFFFFFFFIZ")) loc = new int[]{4, 5, 8, 9};
                else if (d.equals("(Lcom/threed/jpct/Texture;FFFFFFZ)V")) loc = new int[]{4, 5, 6, 7};
                else if (d.startsWith("([IIIFFFFFFZ")) loc = new int[]{6, 7, 8, 9};
                else return mv;
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitCode() {
                        super.visitCode();
                        for (int l : loc) super.visitVarInsn(Opcodes.FLOAD, l);
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "desktop/Nav", "rect", "(FFFF)V", false);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
    }

    /** Widgets del menu (clases con blit + has_touch): Nav.enter(this) al empezar a dibujarse y Nav.exit() al terminar. */
    public static byte[] patchWidget(byte[] cls) {
        final boolean[] has = new boolean[2];
        new ClassReader(cls).accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) {
                if (n.equals("blit")) has[0] = true;
                if (n.equals("has_touch")) has[1] = true;
                return null;
            }
        }, ClassReader.SKIP_CODE);
        if (!has[0] || !has[1]) return cls;
        ClassReader cr = new ClassReader(cls);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, d, sig, ex);
                if (!n.equals("blit") || (acc & Opcodes.ACC_STATIC) != 0 || (acc & Opcodes.ACC_ABSTRACT) != 0) return mv;
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitCode() {
                        super.visitCode();
                        super.visitVarInsn(Opcodes.ALOAD, 0);
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "desktop/Nav", "enter", "(Ljava/lang/Object;)V", false);
                    }
                    @Override public void visitInsn(int op) {
                        if (op >= Opcodes.IRETURN && op <= Opcodes.RETURN) super.visitMethodInsn(Opcodes.INVOKESTATIC, "desktop/Nav", "exit", "()V", false);
                        super.visitInsn(op);
                    }
                };
            }
        }, 0);
        return cw.toByteArray();
    }
}
