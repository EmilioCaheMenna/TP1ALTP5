/**
 * Clase que representa una cuenta bancaria y demuestra el uso de encapsulación.
 */
public class CuentaBancaria {

    // Campos privados: el estado interno está oculto para otras clases.
    // Nadie puede hacer 'cuenta.saldo = 1000000;' desde afuera.
    private String numeroCuenta;
    private double saldo;

    // Constructor para inicializar la cuenta
    public CuentaBancaria(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0.0; // Toda cuenta arranca en 0
    }

    // Método público (interfaz segura) para consultar el saldo
    public double getSaldo() {
        return this.saldo;
    }

    // Método público (interfaz segura) para consultar el número de cuenta
    public String getNumeroCuenta() {
        return this.numeroCuenta;
    }

    // Método público para depositar dinero con validación
    public void depositar(double monto) {
        // Acá está la magia de la encapsulación: validamos antes de modificar el estado
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso de: $" + monto + " en la cuenta " + this.numeroCuenta);
        } else {
            // Protegemos la integridad de los datos evitando montos negativos
            System.out.println("Error: El monto a depositar debe ser mayor a cero. Intento de depósito: $" + monto);
        }
    }

    // Un pequeño main acá mismo solo para probar que funcione
    public static void main(String[] args) {
        CuentaBancaria miCuenta = new CuentaBancaria("ES-123456789");

        System.out.println("Saldo inicial: $" + miCuenta.getSaldo());

        // Intentamos un depósito válido
        miCuenta.depositar(1500.50);
        System.out.println("Saldo actual: $" + miCuenta.getSaldo());

        // Intentamos romper el sistema con un depósito negativo
        miCuenta.depositar(-500.00);
        System.out.println("Saldo final: $" + miCuenta.getSaldo());
    }
}
