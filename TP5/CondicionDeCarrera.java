
/*
 * ============================================================
 * EJERCICIO 2.1: Simulando una anomalía (Condición de Carrera)
 * ============================================================
 */
class Contador {
    private int cuenta = 0;

    // Esta es la "Sección Crítica". Como no tiene control, los hilos se van a pisar.
    public void incrementar() {
        cuenta++; 
    }

    public int getCuenta() {
        return cuenta;
    }
}

/*
 * CLASE PRINCIPAL
 */
public class CondicionDeCarrera {

    public static void main(String[] args) {

        System.out.println("--- EJERCICIO 2.1: CONDICIÓN DE CARRERA ---");

        // 1. Creamos una ÚNICA instancia del contador que ambos hilos van a compartir
        Contador contadorCompartido = new Contador();

        // 2. Definimos la tarea: incrementar el contador 10.000 veces
        Runnable tarea = () -> {
            for (int i = 0; i < 10000; i++) {
                contadorCompartido.incrementar();
            }
        };

        // 3. Creamos dos hilos pasándoles exactamente la misma tarea
        Thread hilo1 = new Thread(tarea, "Hilo-1");
        Thread hilo2 = new Thread(tarea, "Hilo-2");

        // 4. Iniciamos los hilos al mismo tiempo
        System.out.println("Iniciando hilos... (Cada uno debería sumar 10.000)");
        hilo1.start();
        hilo2.start();

        // 5. Usamos join() para decirle al programa principal (main) que ESPERE 
        // a que hilo1 e hilo2 terminen antes de imprimir el resultado final.
        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 6. Mostramos el resultado anómalo
        System.out.println("\nEsperábamos obtener: 20000");
        System.out.println("Resultado real del contador: " + contadorCompartido.getCuenta());
        System.out.println("\n(Si ejecutas el programa varias veces, verás que el número cambia y casi nunca llega a 20000).");
    }
}