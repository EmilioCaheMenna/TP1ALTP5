/**
 * EJERCICIO 4.1: DEFINICIÓN DE INTERFACES
 */
interface Exportable {
    void exportar();
}

interface Auditable {
    void registrarAuditoria();
}

/**
 * CLASE BASE (Reutilizamos la lógica del ejercicio anterior)
 */
abstract class Documento {
    public abstract void procesar();
}

/**
 * EJERCICIO 4.1: IMPLEMENTACIÓN DE MÚLTIPLES INTERFACES
 * Usamos 'implements' seguido de las interfaces separadas por coma.
 */
class Factura extends Documento implements Exportable, Auditable {
    
    @Override
    public void procesar() {
        System.out.println("[FACTURA]: Procesando datos impositivos...");
    }

    // Implementación obligatoria del método de Exportable
    @Override
    public void exportar() {
        System.out.println("[EXPORTAR]: Generando archivo PDF de la factura...");
    }

    // Implementación obligatoria del método de Auditable
    @Override
    public void registrarAuditoria() {
        System.out.println("[AUDITORÍA]: Registro de actividad guardado en el log del sistema.");
    }
}

/**
 * CLASE PRINCIPAL PARA PRUEBAS
 */
public class SistemaInterfaces {

    /**
     * EJERCICIO 4.2: POLIMORFISMO DE INTERFAZ
     * Este método no recibe una 'Factura', recibe cualquier cosa que sea 'Exportable'.
     */
    public static void enviarAImpresion(Exportable documento) {
        System.out.println("--- Iniciando proceso de impresión ---");
        documento.exportar(); // No importa qué objeto sea, sabemos que tiene este método
    }

    public static void main(String[] args) {
        // Creamos el objeto Factura
        Factura miFactura = new Factura();

        System.out.println("--- PRUEBA DE IMPLEMENTACIÓN MÚLTIPLE ---");
        miFactura.procesar();
        miFactura.registrarAuditoria();
        
        System.out.println("\n--- PRUEBA DE POLIMORFISMO DE INTERFAZ ---");
        // Le pasamos la factura al método que solo acepta Exportables
        enviarAImpresion(miFactura);
    }
}