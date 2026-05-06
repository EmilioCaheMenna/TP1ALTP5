import java.util.Arrays; // Importante para poder usar sort() y binarySearch()

public class GestionArreglos {

    public static void main(String[] args) {

        /* * EJERCICIO 1.1: ARREGLOS DE ENTEROS (MATRIZ UNIDIMENSIONAL)
         */
        System.out.println("--- EJERCICIO 1.1: ENTEROS ---");
        
        // 1. Creación de un arreglo de tamaño 5
        int[] numeros = new int[5];

        // 2. Asignación de valores por índice
        numeros[0] = 10;
        numeros[1] = 25;
        numeros[2] = 40; // Este es el tercer elemento
        numeros[3] = 55;
        numeros[4] = 70;

        // 3. Actualización del tercer elemento (índice 2)
        numeros[2] = 100;
        System.out.println("Tercer elemento actualizado a: " + numeros[2]);

        // 4. Recuperar el último elemento usando length
        int ultimoElemento = numeros[numeros.length - 1]; 
        System.out.println("El último elemento es: " + ultimoElemento);


        /* * EJERCICIO 1.2: ORDENAMIENTO Y BÚSQUEDA DE STRINGS
         */
        System.out.println("\n--- EJERCICIO 1.2: STRINGS ---");

        // 1. Arreglo de nombres desordenados
        String[] nombres = {"Zaira", "Emilio", "Lucas", "Belen", "Dante"};
        System.out.println("Original: " + Arrays.toString(nombres));

        // 2. Ordenamiento ascendente
        Arrays.sort(nombres);
        System.out.println("Ordenado: " + Arrays.toString(nombres));

        // 3. Búsqueda binaria de un nombre específico
        String nombreABuscar = "Emilio";
        int posicion = Arrays.binarySearch(nombres, nombreABuscar);

        if (posicion >= 0) {
            System.out.println("El nombre '" + nombreABuscar + "' se encuentra en la posición: " + posicion);
        } else {
            System.out.println("Nombre no encontrado.");
        }
    }
}