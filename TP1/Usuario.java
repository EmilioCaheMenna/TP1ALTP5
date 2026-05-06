/**
 * Clase Usuario para demostrar la sobrecarga de constructores y métodos.
 */
public class Usuario {

    // Variables de clase
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    /*
     * ==========================================
     *        SOBRECARGA DE CONSTRUCTORES
     * ==========================================
     */

    // 1. Constructor por defecto (sin parámetros)
    public Usuario() {
        this.nombre = "Invitado";
        this.edad = 0;
    }

    // 2. Constructor que recibe solo el nombre
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.edad = 0; // Edad por defecto si no se especifica
    }

    // 3. Constructor que recibe nombre y edad
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }


    /*
     * ==========================================
     *          SOBRECARGA DE MÉTODOS
     * ==========================================
     */

    // 1. Método para actualizar solo el correo
    public void actualizarPerfil(String correo) {
        this.correo = correo;
        System.out.println("Perfil actualizado (solo correo): " + this.correo);
    }

    // 2. Método para actualizar correo y teléfono (Mismo nombre, distintos parámetros)
    public void actualizarPerfil(String correo, int telefono) {
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Perfil actualizado (correo y teléfono): " + this.correo + " | " + this.telefono);
    }

    // Método extra para mostrar cómo quedó creado el usuario
    public void mostrarInfoInicial() {
        System.out.println("Usuario creado -> Nombre: " + this.nombre + ", Edad: " + this.edad);
    }


    // Main para probar que todo funcione
    public static void main(String[] args) {
        
        System.out.println("--- PROBANDO CONSTRUCTORES ---");
        
        // Java sabe que tiene que usar el constructor 1 (vacío)
        Usuario user1 = new Usuario(); 
        user1.mostrarInfoInicial();

        // Java sabe que tiene que usar el constructor 2 (un String)
        Usuario user2 = new Usuario("Lucas"); 
        user2.mostrarInfoInicial();

        // Java sabe que tiene que usar el constructor 3 (un String y un int)
        Usuario user3 = new Usuario("Martina", 25); 
        user3.mostrarInfoInicial();


        System.out.println("\n--- PROBANDO MÉTODOS ---");
        
        // Usamos la versión del método que solo pide un String
        user2.actualizarPerfil("lucas@mail.com");

        // Usamos la versión del método que pide String e int
        user3.actualizarPerfil("martina@mail.com", 15443322);
    }
}