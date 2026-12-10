package feip.poo.faciles; // Identifica el paquete de esta clase.

public class CuentaBancaria { // Define el tipo de objeto CuentaBancaria.
    private String titular; // Atributo encapsulado: titular.
    private double saldo; // Atributo encapsulado: saldo.

    public CuentaBancaria(String titular, double saldo) { // Constructor: inicializa el objeto.
        this.titular = titular; // Asigna el parámetro al atributo de la instancia.
        this.saldo = saldo; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitular() { // Permite consultar titular.
        return titular; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitular(String titular) { // Permite modificar titular.
        this.titular = titular; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getSaldo() { // Permite consultar saldo.
        return saldo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void depositar(double monto) { // Método de comportamiento.
        if (monto > 0) { // Solo se permiten depósitos positivos.
            saldo += monto; // Suma el depósito al saldo.
        } // Fin de la validación.
    } // Fin del método.

    public boolean retirar(double monto) { // Método de comportamiento.
        if (monto > 0 && monto <= saldo) { // Verifica monto positivo y fondos suficientes.
            saldo -= monto; // Descuenta el retiro.
            return true; // Informa que se realizó la operación.
        } // Fin de la validación.
        return false; // No modifica el saldo.
    } // Fin del método.
} // Fin de la clase.
