package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Circulo { // Define el tipo de objeto Circulo.
    private double radio; // Atributo encapsulado: radio.

    public Circulo(double radio) { // Constructor: inicializa el objeto.
        this.radio = radio; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getRadio() { // Permite consultar radio.
        return radio; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setRadio(double radio) { // Permite modificar radio.
        this.radio = radio; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double calcularArea() { // Método de comportamiento.
        return Math.PI * radio * radio; // Aplica π por radio al cuadrado.
    } // Fin del método.
} // Fin de la clase.
