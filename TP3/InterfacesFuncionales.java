

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class InterfacesFuncionales {

    public static void main(String[] args) {

        /*
         * ==========================================
         * EJERCICIO 1.1: Interfaces Base y Lambdas
         * ==========================================
         */
        System.out.println("--- EJERCICIO 1.1: INTERFACES BASE ---");

        // 1. Predicate: Recibe algo y devuelve un booleano (true/false)
        Predicate<Integer> esPar = numero -> numero % 2 == 0;
        System.out.println("¿El número 8 es par? " + esPar.test(8));

        // 2. Function: Recibe algo, lo transforma y devuelve otra cosa
        Function<String, Integer> obtenerLongitud = texto -> texto.length();
        System.out.println("Longitud de la palabra 'Programación': " + obtenerLongitud.apply("Programación"));

        // 3. Consumer: Recibe algo y hace una acción, pero no devuelve nada (void)
        Consumer<Integer> imprimirNumero = numero -> System.out.println("El número consumido es: " + numero);
        imprimirNumero.accept(20);

        // 4. Supplier: No recibe nada, pero genera/devuelve algo
        Supplier<Double> generarAleatorio = () -> Math.random();
        System.out.println("Número aleatorio generado: " + generarAleatorio.get());


        /*
         * ==========================================
         * EJERCICIO 1.2: Ordenación con Comparator usando Lambda
         * ==========================================
         */
        System.out.println("\n--- EJERCICIO 1.2: ORDENACIÓN CON LAMBDA ---");

        // Creamos una lista mutable de textos
        List<String> textos = new ArrayList<>(List.of("Git", "Programación", "Java", "TP"));
        System.out.println("Lista original: " + textos);

        // Usamos sort() pasándole la expresión lambda directamente
        // Ordenamos por longitud: restamos la longitud del segundo (b) al primero (a)
        textos.sort((a, b) -> a.length() - b.length());
        
        System.out.println("Lista ordenada por longitud: " + textos);


        /*
         * ==========================================
         * EJERCICIO 1.3: Variantes Primitivas
         * ==========================================
         */
        System.out.println("\n--- EJERCICIO 1.3: VARIANTES PRIMITIVAS ---");

        // ToIntFunction: Variante de Function que devuelve directamente un 'int' primitivo
        ToIntFunction<String> longitudPrimitiva = texto -> texto.length();
        System.out.println("Longitud (ToIntFunction) de 'Visual Studio': " + longitudPrimitiva.applyAsInt("Visual Studio"));

        // IntPredicate: Variante de Predicate que recibe directamente un 'int' primitivo
        IntPredicate esParPrimitivo = numero -> numero % 2 == 0;
        System.out.println("¿El número 15 es par (IntPredicate)? " + esParPrimitivo.test(15));
    }
}