
/*
 * ============================================================
 * EJERCICIO 1.1: Extendiendo la clase Thread
 * ============================================================
 */
class TareaHilo extends Thread {
    private String nombre;

    public TareaHilo(String nombre) {
        this.nombre = nombre;
    }

    // Sobrescribimos el método run() con la tarea a ejecutar
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("-> [Hilo " + nombre + " - extends Thread] ejecutando número: " + i);
            
            // Agregamos una pequeña pausa de 100 milisegundos para forzar
            // a la CPU a intercalar los hilos y que notes la concurrencia.
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

/*
 * ============================================================
 * EJERCICIO 1.2: Implementando la interfaz Runnable
 * ============================================================
 */
class TareaRunnable implements Runnable {
    private String nombre;

    public TareaRunnable(String nombre) {
        this.nombre = nombre;
    }

    // Proveemos el código de la tarea en el método run()
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("=> [Tarea " + nombre + " - implements Runnable] ejecutando número: " + i);
            
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

/*
 * CLASE PRINCIPAL
 */
public class CreacionHilos {

    public static void main(String[] args) {

        System.out.println("--- EJERCICIO 1.1: EJECUCIÓN CON THREAD ---");
        
        // Creamos instancias de la clase que hereda de Thread
        TareaHilo hilo1 = new TareaHilo("A");
        TareaHilo hilo2 = new TareaHilo("B");

        // IMPORTANTE: Llamamos a start() y NO a run()
        // start() le avisa a la JVM que cree un hilo nuevo en segundo plano.
        hilo1.start();
        hilo2.start();

        // Esta pausa en el main es solo para que en la consola no se mezclen 
        // los mensajes del ejercicio 1.1 con los del 1.2 visualmente.
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        System.out.println("\n--- EJERCICIO 1.2: EJECUCIÓN CON RUNNABLE ---");
        
        // 1. Creamos las instancias de la tarea (Runnable)
        TareaRunnable tarea1 = new TareaRunnable("X");
        TareaRunnable tarea2 = new TareaRunnable("Y");

        // 2. Pasamos las tareas al constructor de nuevos Threads
        Thread hilo3 = new Thread(tarea1);
        Thread hilo4 = new Thread(tarea2);

        // 3. Iniciamos los hilos
        hilo3.start();
        hilo4.start();
    }
}