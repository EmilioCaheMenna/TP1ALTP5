
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Clase auxiliar para el Ejercicio 4.4
 */
class Persona {
    private int dni;
    private String nombre;

    public Persona(int dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public int getDni() { return dni; }
    public String getNombre() { return nombre; }
}

public class OperacionesFinalesStreams {

    public static void main(String[] args) {

        /*
         * ============================================================
         * EJERCICIO 4.1: Comprobaciones Lógicas (Match)
         * ============================================================
         */
        System.out.println("--- EJERCICIO 4.1: COMPROBACIONES MATCH ---");
        
        // Usamos una lista base porque un Stream se "consume" y no se puede reusar
        List<Integer> numerosBase = List.of(2, 5, 7, 3, 6, 2, 3);

        boolean hayMayorA5 = numerosBase.stream().anyMatch(n -> n > 5);
        boolean sonTodosPositivos = numerosBase.stream().allMatch(n -> n > 0);
        boolean noHayNegativos = numerosBase.stream().noneMatch(n -> n < 0);

        System.out.println("¿Hay algún número mayor a 5? " + hayMayorA5);
        System.out.println("¿Son todos mayores a 0? " + sonTodosPositivos);
        System.out.println("¿Es cierto que NO hay negativos? " + noHayNegativos);


        /*
         * ============================================================
         * EJERCICIO 4.2: Búsqueda y Clase Optional
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 4.2: OPTIONAL Y FINDFIRST ---");
        
        Stream<Integer> flujoBusqueda = Stream.of(1, 7, 5, 4, 9, 8);

        // findFirst devuelve un Optional porque podría no encontrar nada
        Optional<Integer> primerPar = flujoBusqueda
                .filter(n -> n % 2 == 0)
                .findFirst();

        if (primerPar.isPresent()) {
            System.out.println("Se encontró el primer número par: " + primerPar.get());
        } else {
            System.out.println("No se encontró ningún número par.");
        }


        /*
         * ============================================================
         * EJERCICIO 4.3: Reducción (Reduce)
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 4.3: REDUCCIÓN (SUMA) ---");
        
        Stream<Integer> flujoReduccion = Stream.of(10, 20, 30, 40);

        // Reduce toma dos elementos (a, b) y los combina. Lo hace hasta que queda uno solo.
        Optional<Integer> sumaTotal = flujoReduccion.reduce((a, b) -> a + b);

        System.out.println("La suma total usando reduce es: " + sumaTotal.get());


        /*
         * ============================================================
         * EJERCICIO 4.4: Reducción a Colección (Collect)
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 4.4: COLLECTORS (toList y toMap) ---");

        // 1. Convertir flujo a List
        Stream<Integer> flujoDuplicados = Stream.of(1, 1, 2, 3, 3, 4);
        List<Integer> listaLimpia = flujoDuplicados
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Lista sin duplicados (toList): " + listaLimpia);

        // 2. Convertir flujo de objetos a Map
        Stream<Persona> flujoPersonas = Stream.of(
            new Persona(44555666, "Emilio"),
            new Persona(22333444, "Vanina"),
            new Persona(55666777, "Azul"),
            new Persona(55666888, "Olivia")
        );

        // El primer parámetro es la clave (DNI), el segundo es el valor (Nombre)
        Map<Integer, String> mapaPersonas = flujoPersonas
                .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));

        System.out.println("Mapa generado (toMap): " + mapaPersonas);
    }
}