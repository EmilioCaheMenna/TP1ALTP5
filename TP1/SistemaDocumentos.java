/**
 * EJERCICIO 3.1: CLASE ABSTRACTA
 * Representa la base de cualquier documento del sistema.
 */
abstract class Documento {
    // Método abstracto: define EL QUÉ pero no EL CÓMO.
    public abstract void procesar();
}

/**
 * EJERCICIO 3.2: HERENCIA Y POLIMORFISMO (Factura)
 */
class Factura extends Documento {
    
    @Override
    public void procesar() {
        System.out.println("[FACTURA]: Validando montos e impuestos...");
    }

    /**
     * EJERCICIO 3.3: SOBRECARGA EN CLASE HIJA
     * Un mismo método con distintos parámetros.
     */
    public void procesar(boolean esUrgente) {
        if (esUrgente) {
            System.out.println("[FACTURA URGENTE]: Procesando con prioridad alta.");
        } else {
            procesar(); 
        }
    }
}

/**
 * EJERCICIO 3.2: Otra clase hija para demostrar polimorfismo
 */
class Recibo extends Documento {
    
    @Override
    public void procesar() {
        System.out.println("[RECIBO]: Emitiendo comprobante de pago.");
    }
}

/**
 * CLASE PRINCIPAL DEL EJERCICIO 3
 */
public class SistemaDocumentos {
    public static void main(String[] args) {
        
        System.out.println("--- DEMOSTRACIÓN DE POLIMORFISMO (3.2) ---");

        // Declaramos como Documento pero instanciamos como clases hijas
        Documento doc1 = new Factura();
        Documento doc2 = new Recibo();

        // Polimorfismo en acción: cada uno se procesa a su manera
        doc1.procesar(); 
        doc2.procesar(); 

        System.out.println("\n--- DEMOSTRACIÓN DE SOBRECARGA (3.3) ---");
        
        // Para usar la sobrecarga específica, usamos la referencia de Factura
        Factura miFactura = new Factura();
        miFactura.procesar(true); // Versión urgente
    }
}