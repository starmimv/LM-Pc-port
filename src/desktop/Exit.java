package desktop;

/** Salida garantizada: si el juego no termina solo despues de cerrar la ventana, se fuerza (evita procesos en segundo plano). */
public final class Exit {
    private Exit() {}
    private static volatile boolean armed;

    public static void arm() {
        if (armed) return;
        armed = true;
        Thread w = new Thread(() -> {
            try { Thread.sleep(10000); } catch (InterruptedException e) { return; }
            System.out.println("[salida] el juego no cerro solo: forzando cierre");
            Runtime.getRuntime().halt(0);
        }, "cierre-forzado");
        w.setDaemon(true); w.start();
    }
}
