
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class ManejoSetsDeque {

    public static void main(String[] args) {

        /*
         * ==========================================
         * EJERCICIO 3.1: Unicidad en Sets (HashSet)
         * ==========================================
         */
        System.out.println("--- EJERCICIO 3.1: HASHSET (Sin duplicados) ---");
        
        Set<Integer> numeros = new HashSet<>();

        // Intentamos agregar el mismo número 3 veces
        numeros.add(99);
        numeros.add(99);
        numeros.add(99);
        
        // Agregamos otros números para ver el orden
        numeros.add(42);
        numeros.add(7);
        numeros.add(150);

        // Verificamos el tamaño (debería contar el 99 una sola vez)
        System.out.println("Tamaño del Set (size): " + numeros.size());
        
        // Comprobamos si existe un número
        boolean existe = numeros.contains(42);
        System.out.println("¿Contiene el 42? " + existe);

        // Eliminamos un número
        numeros.remove(7);
        System.out.println("Tras eliminar el 7: " + numeros); 
        // Nota: Al imprimir, notarás que no respetan el orden en el que fueron ingresados.


        /*
         * ==========================================
         * EJERCICIO 3.2: Colas de doble extremo (ArrayDeque)
         * ==========================================
         */
        System.out.println("\n--- EJERCICIO 3.2: ARRAYDEQUE (Doble extremo) ---");

        Deque<String> tareas = new ArrayDeque<>();

        // Agregamos elementos al inicio y al final
        tareas.addLast("Estudiar Java");      // Va al final
        tareas.addLast("Hacer resumen");      // Va al final
        tareas.addFirst("Preparar el mate");  // Va al principio de todo

        System.out.println("Cola inicial: " + tareas);

        // Recuperamos y eliminamos de los extremos
        String primeraTarea = tareas.removeFirst();
        System.out.println("Se completó la primera tarea: " + primeraTarea);

        String ultimaTarea = tareas.removeLast();
        System.out.println("Se eliminó la última tarea: " + ultimaTarea);

        System.out.println("Cola final: " + tareas);
    }
}