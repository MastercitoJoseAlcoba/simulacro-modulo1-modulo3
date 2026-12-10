package feip.poo.examen.e19; // Identifica el paquete de esta clase.

public class Cuenta { // Cuenta con invariante de saldo no negativo.
    private final String titular; // Titular fijo.
    private double saldo; // Saldo modificable solo por operaciones válidas.
    public Cuenta(String titular, double saldo) { // Inicializa la cuenta.
        if (saldo < 0) { // Valida el saldo inicial.
            throw new IllegalArgumentException("Saldo negativo"); // Impide un estado inválido.
        } // Fin de la validación.
        this.titular = titular; // Guarda el titular.
        this.saldo = saldo; // Guarda el saldo validado.
    } // Fin del constructor.
    public String getTitular() { // Consulta el titular.
        return titular; // Devuelve el dato.
    } // Fin del getter.
    public double getSaldo() { // Consulta el saldo.
        return saldo; // Devuelve el dato.
    } // Fin del getter.
    public void depositar(double monto) { // Realiza un depósito.
        if (monto <= 0) { // Verifica el monto.
            throw new IllegalArgumentException("Monto invalido"); // Rechaza el depósito.
        } // Fin de la validación.
        saldo += monto; // Actualiza el saldo solo después de validar.
    } // Fin del método.
    public void retirar(double monto) { // Realiza un retiro.
        if (monto <= 0 || monto > saldo) { // Comprueba ambas causas de rechazo.
            throw new IllegalArgumentException("Retiro invalido"); // Mantiene el saldo intacto.
        } // Fin de la validación.
        saldo -= monto; // Descuenta el monto válido.
    } // Fin del método.
} // Fin de la clase.
