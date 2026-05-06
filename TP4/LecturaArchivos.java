
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LecturaArchivos {

    public static void main(String[] args) {

        System.out.println("--- EJERCICIO 4.1: TRY-WITH-RESOURCES ---");

        // El archivo debe estar en la carpeta principal del proyecto para que lo encuentre fácilmente
        String nombreArchivo = "personas.txt";

        /*
         * Al declarar el BufferedReader dentro de los paréntesis del try,
         * Java sabe que debe llamar a br.close() automáticamente al terminar,
         * sin importar si la lectura fue exitosa o si ocurrió un error.
         */
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            
            System.out.println("Leyendo el archivo '" + nombreArchivo + "':\n");
            String linea;
            
            // Leemos línea por línea hasta que no haya más contenido (null)
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            
            System.out.println("\n[Lectura finalizada. El archivo se cerró automáticamente]");

        } catch (IOException e) {
            // Capturamos cualquier error de entrada/salida (ej. el archivo no existe)
            System.out.println("Error procesando el archivo: " + e.getMessage());
            System.out.println("Asegurate de haber creado 'personas.txt' en la carpeta correcta.");
        }
    }
}