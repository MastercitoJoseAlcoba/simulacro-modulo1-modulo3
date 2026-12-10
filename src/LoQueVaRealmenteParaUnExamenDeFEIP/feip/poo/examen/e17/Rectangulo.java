package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class Rectangulo extends Figura { // Figura rectangular.
    private final double base; // Dimensión horizontal.
    private final double altura; // Dimensión vertical.
    public Rectangulo(double base, double altura) { // Inicializa dimensiones.
        this.base = base; // Guarda la base.
        this.altura = altura; // Guarda la altura.
    } // Fin del constructor.
    @Override // Implementa el contrato abstracto.
    public double area() { // Calcula el área rectangular.
        return base * altura; // Multiplica las dimensiones.
    } // Fin del método.
} // Fin de la clase.
