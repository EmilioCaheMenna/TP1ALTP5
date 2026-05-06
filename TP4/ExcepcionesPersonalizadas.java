
/*
 * ============================================================
 * EJERCICIO 3.1: EXCEPCIÓN CHECKED (Hereda de Exception)
 * El compilador nos OBLIGA a tratarla (try/catch o throws).
 * ============================================================
 */
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Al ser una excepción 'Checked', debemos avisar en la firma con 'throws'
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Error: Saldo insuficiente. Saldo actual: $" + saldo);
        }
        this.saldo -= monto;
        System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
    }
}

/*
 * ============================================================
 * EJERCICIO 3.2: EXCEPCIÓN UNCHECKED (Hereda de RuntimeException)
 * El compilador NO nos obliga a capturarla.
 * ============================================================
 */
class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            // No necesitamos declarar 'throws' en la firma del constructor
            throw new ProductoInvalidoException("Error: El precio de '" + nombre + "' debe ser mayor a cero.");
        }
        this.nombre = nombre;
        this.precio = precio;
        System.out.println("Producto creado: " + nombre + " ($" + precio + ")");
    }
}

/*
 * CLASE PRINCIPAL
 */
public class ExcepcionesPersonalizadas {

    public static void main(String[] args) {

        System.out.println("--- PRUEBA 3.1: EXCEPCIÓN CHECKED ---");
        CuentaBancaria miCuenta = new CuentaBancaria(1000);
        
        try {
            // Intentamos retirar más de lo que hay.
            // Si borrás el try/catch, VS Code te marcará error de compilación.
            miCuenta.retirar(1500);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Captura obligatoria: " + e.getMessage());
        }


        System.out.println("\n--- PRUEBA 3.2: EXCEPCIÓN UNCHECKED ---");
        
        /*
         * NOTA: Java no me obliga a poner try/catch aquí.
         * Si ejecutas esta línea sin el try/catch, el programa simplemente
         * se detiene y muestra el error en la consola (Crash).
         */
        try {
            Producto laptop = new Producto("Laptop Gamer", -500);
        } catch (ProductoInvalidoException e) {
            System.out.println("Captura opcional: " + e.getMessage());
        }

        System.out.println("\nEl programa continuó su ejecución normalmente.");
    }
}