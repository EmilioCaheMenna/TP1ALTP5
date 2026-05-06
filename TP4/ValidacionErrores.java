
public class ValidacionErrores {

    /**
     * EJERCICIO 2.1 y 2.2: Validar entradas, Fallar Rápido y Mensajes Claros
     */
    public static void registrarUsuario(String nombre, int edad) {
        
        // 1. Fail-fast: Validamos el nombre primero
        // Usamos trim() para evitar que nos pasen un texto solo con espacios ("   ")
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El nombre no puede ser nulo o estar en blanco.");
        }
        
        // 2. Fail-fast: Validamos la edad con un mensaje explícito (Ejercicio 2.2)
        if (edad < 0) {
            throw new IllegalArgumentException("Error: La edad no puede ser negativa.");
        }

        // Si el código llega hasta acá, significa que los datos son 100% válidos
        System.out.println("Usuario registrado exitosamente -> Nombre: " + nombre + ", Edad: " + edad);
    }

    public static void main(String[] args) {

        System.out.println("--- PRUEBAS DE VALIDACIÓN Y FAIL-FAST ---");

        // Prueba 1: Datos correctos
        try {
            System.out.println("\nIntento 1 (Datos válidos):");
            registrarUsuario("Lucas", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        // Prueba 2: Forzamos el error con la edad (Ejercicio 2.2 - Captura específica)
        try {
            System.out.println("\nIntento 2 (Edad inválida):");
            registrarUsuario("Martina", -5);
        } catch (IllegalArgumentException e) {
            // Capturamos específicamente IllegalArgumentException, NO una Exception genérica
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        // Prueba 3: Forzamos el error con un nombre en blanco
        try {
            System.out.println("\nIntento 3 (Nombre en blanco):");
            registrarUsuario("   ", 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }
}