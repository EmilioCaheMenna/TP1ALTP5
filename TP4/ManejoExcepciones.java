
public class ManejoExcepciones {

    public static void main(String[] args) {

        /*
         * ============================================================
         * EJERCICIO 1.1: Bloques try/catch y captura de información
         * ============================================================
         */
        System.out.println("--- EJERCICIO 1.1: TRY/CATCH BÁSICO ---");
        
        try {
            // Intentamos convertir letras a número (esto va a fallar)
            int numeroConvertido = Integer.parseInt("abc");
            System.out.println("El número es: " + numeroConvertido);
        } catch (NumberFormatException e) {
            // Capturamos el error y mostramos sus detalles
            System.out.println("¡Error capturado!");
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Tipo de clase: " + e.getClass().getName());
        }


        /*
         * ============================================================
         * EJERCICIO 1.2: El bloque finally
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 1.2: BLOQUE FINALLY ---");
        
        try {
            // Intentamos dividir por cero (esto va a lanzar ArithmeticException)
            System.out.println("Intentando dividir 10 / 0...");
            int division = 10 / 0;
            System.out.println("Resultado: " + division);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        } finally {
            // Esto se ejecuta SIEMPRE, falle o no el programa
            System.out.println("Limpieza final");
        }


        /*
         * ============================================================
         * EJERCICIO 1.3: Uso de multi-catch (Java 7+)
         * ============================================================
         */
        System.out.println("\n--- EJERCICIO 1.3: MULTI-CATCH ---");
        
        // Podés probar cambiando este valor a "abc" o a "5" para ver distintos comportamientos
        String textoRecibido = "0"; 

        try {
            int numero = Integer.parseInt(textoRecibido); // Puede lanzar NumberFormatException
            int resultado = 100 / numero;                 // Puede lanzar ArithmeticException
            System.out.println("Resultado de 100 / " + numero + " = " + resultado);
            
        } catch (NumberFormatException | ArithmeticException e) {
            // Capturamos cualquiera de los dos errores en un solo bloque
            System.out.println("Error de cálculo o conversión");
        }
    }
}