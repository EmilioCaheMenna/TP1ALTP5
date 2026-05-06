
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ManejoListas {

    public static void main(String[] args) {

        /*
         * ==========================================
         * EJERCICIO 2.1: Operaciones CRUD en ArrayList
         * ==========================================
         */
        System.out.println("--- EJERCICIO 2.1: ARRAYLIST (CRUD) ---");
        
        List<String> materias = new ArrayList<>();
        
        materias.add("Matemática");
        materias.add("Física");
        materias.add("Programación");
        System.out.println("Lista inicial: " + materias);

        materias.set(1, "Base de Datos"); 
        System.out.println("Tras actualizar (set): " + materias);

        String primeraMateria = materias.get(0);
        System.out.println("El primer elemento (get) es: " + primeraMateria);

        materias.remove(materias.size() - 1); 
        System.out.println("Tras eliminar el último (remove): " + materias);


        /*
         * ==========================================
         * EJERCICIO 2.2: Listas Inmutables vs LinkedList
         * ==========================================
         */
        System.out.println("\n--- EJERCICIO 2.2: INMUTABILIDAD Y LINKEDLIST ---");

        List<String> dias = List.of("Lunes", "Martes", "Miércoles");
        System.out.println("Lista Inmutable: " + dias);

        try {
            System.out.println("Intentando agregar 'Jueves' a la lista inmutable...");
            dias.add("Jueves");
        } catch (UnsupportedOperationException e) {
            System.out.println("¡ERROR CAPTURADO! -> No se puede modificar: " + e.toString());
        }

        LinkedList<String> diasMutables = new LinkedList<>(dias);
        System.out.println("\nNueva LinkedList (Mutable): " + diasMutables);

        diasMutables.add(1, "Feriado"); 
        System.out.println("Tras insertar en el medio: " + diasMutables);
    }
}