package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Calculadora { // Define el tipo de objeto Calculadora.
    private double a; // Atributo encapsulado: a.
    private double b; // Atributo encapsulado: b.

    public Calculadora(double a, double b) { // Constructor: inicializa el objeto.
        this.a = a; // Asigna el parámetro al atributo de la instancia.
        this.b = b; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getA() { // Permite consultar a.
        return a; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setA(double a) { // Permite modificar a.
        this.a = a; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getB() { // Permite consultar b.
        return b; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setB(double b) { // Permite modificar b.
        this.b = b; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double sumar() { // Método de comportamiento.
        return a + b; // Calcula la suma.
    } // Fin del método.

    public double restar() { // Método de comportamiento.
        return a - b; // Calcula la resta.
    } // Fin del método.

    public double multiplicar() { // Método de comportamiento.
        return a * b; // Calcula el producto.
    } // Fin del método.

    public double dividir() { // Método de comportamiento.
        if (b == 0) { // Comprueba que el divisor no sea cero.
            throw new IllegalArgumentException("Divisor cero"); // Interrumpe la operación inválida.
        } // Fin de la validación.
        return a / b; // Calcula el cociente.
    } // Fin del método.
} // Fin de la clase.
