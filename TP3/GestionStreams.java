
import java.util.stream.Stream;

public class GestionStreams {

    public static void main(String[] args) {

        /*
         * ============================================================
         * EJERCICIO 2.1: Creación, Distinción, Salto y Límite
         * ============================================================
         */
        System.out.println("--- EJERCICIO 2.1: FLUJO DE NÚMEROS ---");
        
        long resultadoCount = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()      // Elimina duplicados: quedan [2, 5, 3, 6, 4]
                .skip(1)        // Salta el primero (2): quedan [5, 3, 6, 4]
                .limit(3)       // Toma los 3 siguientes: quedan [5, 3, 6]
                .count();       // Operación final que cuenta los elementos

        System.out.println("El número total de elementos resultantes es: " + resultadoCount);


        /*
         * ============================================================
         * EJERCICIO 2.2: Filtrado y Procesamiento Intermedio (Peek)
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 2.2: FILTRADO Y PEEK ---");

        // Creamos un Stream de enteros para procesar
        Stream<Integer> flujoEnteros = Stream.of(1, 8, 2, 5, 3, 7, 4);

        System.out.println("Iniciando procesamiento de valores mayores a 3:");
        
        long totalProcesados = flujoEnteros
                .filter(s -> s > 3)                // Solo pasan los números > 3
                .peek(n -> System.out.println("Fluyendo por el pipeline: " + n)) // Acción intermedia
                .count();                          // Dispara la ejecución del stream

        System.out.println("Total de números que superaron el filtro: " + totalProcesados);
    }
}