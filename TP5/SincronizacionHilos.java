
/*
 * ============================================================
 * EJERCICIO 3.1: Sincronización de Métodos
 * ============================================================
 */
class ContadorSincronizado {
    private int cuenta = 0;

    // Al agregar 'synchronized', solo un hilo puede ejecutar este método a la vez.
    // El resto de los hilos deben esperar su turno.
    public synchronized void incrementar() {
        cuenta++;
    }

    public int getCuenta() {
        return cuenta;
    }
}

/*
 * ============================================================
 * EJERCICIO 3.2: Bloques Sincronizados (Más eficiente)
 * ============================================================
 */
class ContadorBloque {
    private int cuenta = 0;
    // Creamos un objeto específico para usarlo como "llave" del candado
    private final Object candado = new Object();

    public void incrementar() {
        // Solo sincronizamos la línea exacta que modifica el recurso
        synchronized(candado) {
            cuenta++;
        }
    }

    public int getCuenta() {
        return cuenta;
    }
}

/*
 * CLASE PRINCIPAL
 */
public class SincronizacionHilos {

    public static void main(String[] args) {

        System.out.println("--- EJERCICIO 3.1: MÉTODOS SINCRONIZADOS ---");
        ContadorSincronizado cont1 = new ContadorSincronizado();
        ejecutarPrueba(cont1);

        System.out.println("\n--- EJERCICIO 3.2: BLOQUES SINCRONIZADOS ---");
        ContadorBloque cont2 = new ContadorBloque();
        ejecutarPruebaBloque(cont2);
    }

    // Método auxiliar para no repetir código de creación de hilos
    private static void ejecutarPrueba(ContadorSincronizado contador) {
        Runnable tarea = () -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        };

        Thread h1 = new Thread(tarea);
        Thread h2 = new Thread(tarea);

        h1.start(); h2.start();

        try {
            h1.join(); h2.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        System.out.println("Resultado final esperado: 20000");
        System.out.println("Resultado real obtenido: " + contador.getCuenta());
    }

    private static void ejecutarPruebaBloque(ContadorBloque contador) {
        Runnable tarea = () -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        };

        Thread h1 = new Thread(tarea);
        Thread h2 = new Thread(tarea);

        h1.start(); h2.start();

        try {
            h1.join(); h2.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        System.out.println("Resultado final esperado: 20000");
        System.out.println("Resultado real obtenido: " + contador.getCuenta());
    }
}