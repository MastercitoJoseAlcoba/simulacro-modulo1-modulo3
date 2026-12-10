package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Temperatura { // Define el tipo de objeto Temperatura.
    private double celsius; // Atributo encapsulado: celsius.

    public Temperatura(double celsius) { // Constructor: inicializa el objeto.
        this.celsius = celsius; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getCelsius() { // Permite consultar celsius.
        return celsius; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setCelsius(double celsius) { // Permite modificar celsius.
        this.celsius = celsius; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double aFahrenheit() { // Método de comportamiento.
        return celsius * 9.0 / 5.0 + 32; // Aplica la fórmula de conversión.
    } // Fin del método.
} // Fin de la clase.
