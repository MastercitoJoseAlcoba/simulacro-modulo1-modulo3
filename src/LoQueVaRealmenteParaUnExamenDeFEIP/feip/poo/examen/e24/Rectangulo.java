package feip.poo.examen.e24; // Identifica el paquete de esta clase.

public class Rectangulo { // Representa un rectángulo válido.
    private double base; // Base mutable mediante redimensionar.
    private double altura; // Altura mutable mediante redimensionar.
    public Rectangulo(double lado) { // Constructor sobrecargado para cuadrados.
        this(lado, lado); // Reutiliza el constructor de dos argumentos.
    } // Fin del constructor.
    public Rectangulo(double base, double altura) { // Constructor principal.
        if (base <= 0 || altura <= 0) { // Valida dimensiones positivas.
            throw new IllegalArgumentException("Dimension invalida"); // Rechaza datos incorrectos.
        } // Fin de la validación.
        this.base = base; // Guarda la base.
        this.altura = altura; // Guarda la altura.
    } // Fin del constructor.
    public double getBase() { // Consulta la base.
        return base; // Devuelve el atributo.
    } // Fin del getter.
    public double getAltura() { // Consulta la altura.
        return altura; // Devuelve el atributo.
    } // Fin del getter.
    public double area() { // Calcula el área actual.
        return base * altura; // Multiplica las dimensiones.
    } // Fin del método.
    public void redimensionar(double factor) { // Escala ambas dimensiones.
        if (factor <= 0) { // Comprueba que el factor sea válido.
            throw new IllegalArgumentException("Factor invalido"); // No cambia el objeto.
        } // Fin de la validación.
        base *= factor; // Escala la base.
        altura *= factor; // Escala la altura.
    } // Fin del método.
} // Fin de la clase.
