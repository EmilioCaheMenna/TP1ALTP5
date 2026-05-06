
/*
 * ============================================================
 * CLASE PARA EJERCICIO 4.1: Identidad y Prioridades
 * ============================================================
 */
class TareaPrioridad extends Thread {
    public TareaPrioridad(String nombre) {
        super(nombre);
    }

    @Override
    public void run() {
        // Obtenemos la identidad completa del hilo actual
        Thread actual = Thread.currentThread();
        System.out.println("[ID] Hola, soy el " + actual.getName() + 
                           " | Prioridad: " + actual.getPriority());
        
        for (int i = 0; i < 3; i++) {
            System.out.println(actual.getName() + " trabajando...");
            Thread.yield(); // Sugiere al scheduler pasar a otro hilo para ver la alternancia
        }
    }
}

/*
 * ============================================================
 * CLASE PARA EJERCICIO 4.2: Espera e Interrupción
 * ============================================================
 */
class TareaLarga extends Thread {
    @Override
    public void run() {
        try {
            System.out.println("[TareaLarga] Iniciando proceso pesado de 5 segundos...");
            // Simulamos una tarea que tarda mucho tiempo
            Thread.sleep(5000);
            System.out.println("[TareaLarga] ¡Proceso terminado con éxito!");
        } catch (InterruptedException e) {
            // Se produce cuando el hilo es interrumpido mientras está en sleep()
            System.out.println("[TareaLarga] ¡ATENCIÓN! Fui interrumpido mientras dormía.");
        }
    }
}

/*
 * CLASE PRINCIPAL
 */
public class ControlHilos {

    public static void main(String[] args) {

        /* * EJERCICIO 4.1: PRIORIDADES
         */
        System.out.println("--- EJERCICIO 4.1: PRIORIDADES ---");
        TareaPrioridad hp1 = new TareaPrioridad("Hilo-Baja-Prioridad");
        TareaPrioridad hp2 = new TareaPrioridad("Hilo-Alta-Prioridad");

        hp1.setPriority(Thread.MIN_PRIORITY); // Prioridad 1
        hp2.setPriority(Thread.MAX_PRIORITY); // Prioridad 10

        hp1.start();
        hp2.start();

        // Esperamos un poco para que terminen antes de seguir con el 4.2
        try { Thread.sleep(500); } catch (InterruptedException e) {}


        /* * EJERCICIO 4.2: JOIN E INTERRUPT
         */
        System.out.println("\n--- EJERCICIO 4.2: ESPERA (JOIN) ---");
        TareaLarga tLarga = new TareaLarga();
        tLarga.start();

        System.out.println("[Main] El hilo principal espera a que termine la tarea larga...");
        try {
            // Detiene al main hasta que tLarga finalice
            tLarga.join(); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("[Main] El hilo principal continúa porque la tarea ya terminó o fue interrumpida.");


        System.out.println("\n--- EXPERIMENTO: INTERRUPCIÓN ---");
        TareaLarga tInterrumpible = new TareaLarga();
        tInterrumpible.start();

        try {
            // Dejamos que trabaje solo 1 segundo y lo cortamos
            Thread.sleep(1000); 
            System.out.println("[Main] Ya esperé demasiado. Voy a interrumpir el hilo...");
            tInterrumpible.interrupt(); // Instamos a la JVM a detenerlo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}