/**
 * Clase Reporte para demostrar el uso de métodos con y sin retorno,
 * y ahora también el uso de argumentos variables (var-args).
 */
public class Reporte {

    // Método SIN retorno (Ejercicio 2.1)
    public void generarEncabezado() {
        System.out.println("======================================");
        System.out.println("        REPORTE DEL SISTEMA           ");
        System.out.println("======================================");
    }

    // Método CON retorno (Ejercicio 2.1)
    public String obtenerCuerpo() {
        return "Este es el cuerpo del reporte.\nEl sistema opera con normalidad.";
    }

    /*
     * ==========================================
     *        EJERCICIO 2.3: VAR-ARGS
     * ==========================================
     */
    // Método que acepta una cantidad variable de Strings
    public void agregarSecciones(String... secciones) {
        System.out.println("Procesando secciones del reporte...");
        
        // Verificamos si no se pasó ninguna sección (el arreglo está vacío)
        if (secciones.length == 0) {
            System.out.println(" -> No se incluyeron secciones adicionales.");
        } else {
            // Recorremos los argumentos internamente usando un bucle for-each
            for (String seccion : secciones) {
                System.out.println(" -> Sección añadida: " + seccion);
            }
        }
        System.out.println(); // Un salto de línea para emprolijar la consola
    }

    public static void main(String[] args) {
        Reporte miReporte = new Reporte();

        // Mostramos lo que ya teníamos
        miReporte.generarEncabezado();
        System.out.println(miReporte.obtenerCuerpo());
        System.out.println();

        // 1. Llamamos al método pasándole TRES cadenas distintas
        System.out.println("--- PRUEBA 1: Pasando 3 argumentos ---");
        miReporte.agregarSecciones("Introducción", "Análisis Financiero", "Conclusiones y Recomendaciones");

        // 2. Llamamos al método SIN pasarle ningún argumento
        System.out.println("--- PRUEBA 2: Sin pasar argumentos ---");
        miReporte.agregarSecciones();
    }
}