/**
 * Esta clase representa el Sistema Gestor principal de la aplicación.
 * Su propósito es inicializar, configurar y administrar los recursos 
 * generales del sistema.
 */
public class SistemaGestor {

    /*
     * EXPLICACIÓN DE LOS MODIFICADORES STATIC Y FINAL:
     * 
     * - 'static': Hace que este campo pertenezca a la clase en sí (SistemaGestor) 
     *   y no a los objetos o instancias que se creen de ella. Es decir, 
     *   existe una única copia de 'MAX_CONEXIONES' en la memoria compartida 
     *   por todo el programa, sin necesidad de hacer un 'new SistemaGestor()'.
     * 
     * - 'final': Convierte a la variable en una constante. Esto significa que 
     *   su valor (10) se bloquea y no puede ser reasignado ni modificado 
     *   en ninguna otra parte de la ejecución del programa.
     */
    public static final int MAX_CONEXIONES = 10;

    // Método para imprimir el valor de la constante
    public void imprimirConexiones() {
        System.out.println("El límite máximo de conexiones es: " + MAX_CONEXIONES);
    }

    public static void main(String[] args) {
        
        // Comentarios de la sección anterior
        // Variable que indica si el modo de depuración (debug) está activado
        boolean modoDebug = true;

        /*
         * BLOQUE DE CONFIGURACIÓN INICIAL
         */
        String servidor = "localhost";
        int puerto = 8080;
        
        // Creamos una instancia para probar el nuevo método
        SistemaGestor gestor = new SistemaGestor();
        gestor.imprimirConexiones();
        
        // NOTA: Si intentáramos hacer MAX_CONEXIONES = 15; 
        // el programa daría un error de compilación.
    }
}