
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class ManejoMapas {

    public static void main(String[] args) {

        /*
         * ==========================================
         * EJERCICIO 4.1: Manejo de HashMap
         * ==========================================
         */
        System.out.println("--- EJERCICIO 4.1: HASHMAP (Clave-Valor) ---");
        
        // El primer parámetro es el ID (Integer) y el segundo el Nombre (String)
        Map<Integer, String> usuarios = new HashMap<>();

        // 1. Agregar entradas usando put()
        usuarios.put(105, "Emilio");
        usuarios.put(101, "Lucas");
        usuarios.put(110, "Zaira");
        usuarios.put(103, "Belen");

        // 2. Recuperar un nombre usando get()
        String nombreRecuperado = usuarios.get(105);
        System.out.println("Usuario con ID 105: " + nombreRecuperado);

        // 3. Actualizar un nombre existente usando replace()
        usuarios.replace(101, "Lucas Gaston");
        System.out.println("Tras actualizar ID 101: " + usuarios.get(101));

        // 4. Eliminar un registro usando remove()
        usuarios.remove(110);
        System.out.println("Mapa tras eliminar ID 110: " + usuarios);


        /*
         * ==========================================
         * EJERCICIO 4.2: Ordenamiento con TreeMap
         * ==========================================
         */
        System.out.println("\n--- EJERCICIO 4.2: TREEMAP (Ordenado por clave) ---");

        // TreeMap ordena automáticamente por la clave (ID)
        Map<Integer, String> usuariosOrdenados = new TreeMap<>(usuarios);
        
        // Agregamos uno nuevo para ver cómo se acomoda solo
        usuariosOrdenados.put(100, "Dante");

        System.out.println("Recorriendo el TreeMap (se verá ordenado por ID):");
        
        // Utilizamos keySet() para obtener las claves y recorrerlas
        for (Integer id : usuariosOrdenados.keySet()) {
            String nombre = usuariosOrdenados.get(id);
            System.out.println("ID: " + id + " | Nombre: " + nombre);
        }
    }
}