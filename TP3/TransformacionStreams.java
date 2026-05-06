
import java.util.List;
import java.util.stream.Stream;

public class TransformacionStreams {

    public static void main(String[] args) {

        /*
         * ============================================================
         * EJERCICIO 3.1: Transformación con Map (Mayúsculas)
         * ============================================================
         */
        System.out.println("--- EJERCICIO 3.1: MAP (Mayúsculas) ---");
        Stream<String> nombres = Stream.of("Juan", "Maria", "Ana");
        
        nombres.map(s -> s.toUpperCase())
               .forEach(n -> System.out.println("Nombre en mayúsculas: " + n));


        /*
         * ============================================================
         * EJERCICIO 3.2: Map a tipos primitivos e IntStream
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 3.2: MAP TO INT (Suma de letras) ---");
        List<String> nombresLista = List.of("Juan", "Maria", "Ana");

        int sumaTotalLetras = nombresLista.stream()
                .mapToInt(s -> s.length()) // Transforma el flujo de String a int (IntStream)
                .sum();                    // Operación final de suma

        System.out.println("La suma total de letras de todos los nombres es: " + sumaTotalLetras);


        /*
         * ============================================================
         * EJERCICIO 3.3: Aplanamiento con FlatMap
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 3.3: FLATMAP (Aplanando sublistas) ---");
        
        // Lista que contiene sublistas de nombres
        List<List<String>> datosRelacionados = List.of(
            List.of("Juan", "Maria"),
            List.of("Ana", "Sebastian", "Pedro"),
            List.of("Luis", "Catalina")
        );

        long nombresLargos = datosRelacionados.stream()
                .flatMap(sublista -> sublista.stream()) // "Aplana" las sublistas en un solo Stream
                .filter(nombre -> nombre.length() > 4)   // Filtra nombres con más de 4 caracteres
                .peek(n -> System.out.println("Nombre que pasa el filtro (>4): " + n))
                .count();

        System.out.println("Total de nombres largos encontrados: " + nombresLargos);


        /*
         * ============================================================
         * EJERCICIO 3.4: Ordenación Natural y por Longitud
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 3.4: SORTED (Ordenación) ---");
        List<String> frutas = List.of("Manzana", "Pera", "Kiwi", "Banana", "Uva");

        System.out.println("Orden natural (alfabético):");
        frutas.stream()
              .sorted()
              .forEach(f -> System.out.print(f + " "));
        
        System.out.println("\n\nOrden personalizado (por longitud de caracteres):");
        frutas.stream()
              .sorted((a, b) -> a.length() - b.length())
              .forEach(f -> System.out.println(" - " + f + " (" + f.length() + " letras)"));
    }
}