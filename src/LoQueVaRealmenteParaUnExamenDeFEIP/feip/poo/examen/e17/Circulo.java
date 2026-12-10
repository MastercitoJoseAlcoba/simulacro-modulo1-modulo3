package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class Circulo extends Figura { // Figura circular.
    private final double radio; // Radio de la figura.
    public Circulo(double radio) { // Inicializa el radio.
        this.radio = radio; // Guarda el dato.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double area() { // Calcula el área circular.
        return Math.PI * radio * radio; // Aplica πr².
    } // Fin del método.
} // Fin de la clase.
