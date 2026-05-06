
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * EJERCICIO 5.1: Clase Empleado con Orden Natural (Comparable)
 * Implementamos Comparable para que, por defecto, se ordenen por EDAD.
 */
class Empleado implements Comparable<Empleado> {
    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    // Orden natural: por edad de menor a mayor
    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.getEdad());
    }

    @Override
    public String toString() {
        return "Empleado{nombre='" + nombre + "', edad=" + edad + "}";
    }
}

/**
 * EJERCICIO 5.2: Orden Personalizado (Comparator)
 * Creamos una regla distinta para ordenar por NOMBRE.
 */
class ComparadorPorNombre implements Comparator<Empleado> {
    @Override
    public int compare(Empleado e1, Empleado e2) {
        return e1.getNombre().compareTo(e2.getNombre());
    }
}

/**
 * CLASE PRINCIPAL
 */
public class GestionEmpleados {

    public static void main(String[] args) {
        
        List<Empleado> listaEmpleados = new ArrayList<>();
        
        // Agregamos varios empleados
        listaEmpleados.add(new Empleado("Zaira", 28));
        listaEmpleados.add(new Empleado("Lucas", 22));
        listaEmpleados.add(new Empleado("Martina", 35));
        listaEmpleados.add(new Empleado("Emilio", 20));

        System.out.println("--- LISTA ORIGINAL ---");
        listaEmpleados.forEach(System.out::println);

        /*
         * PRUEBA EJERCICIO 5.1: Orden Natural (Comparable)
         */
        Collections.sort(listaEmpleados);
        System.out.println("\n--- ORDENADO POR EDAD (Comparable) ---");
        listaEmpleados.forEach(System.out::println);

        /*
         * PRUEBA EJERCICIO 5.2: Orden Personalizado (Comparator)
         */
        Collections.sort(listaEmpleados, new ComparadorPorNombre());
        System.out.println("\n--- ORDENADO POR NOMBRE (Comparator) ---");
        listaEmpleados.forEach(System.out::println);
    }
}