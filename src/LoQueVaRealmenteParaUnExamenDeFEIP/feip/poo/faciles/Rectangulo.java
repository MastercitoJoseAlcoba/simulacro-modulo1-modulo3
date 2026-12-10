package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Rectangulo { // Define el tipo de objeto Rectangulo.
    private double base; // Atributo encapsulado: base.
    private double altura; // Atributo encapsulado: altura.

    public Rectangulo(double base, double altura) { // Constructor: inicializa el objeto.
        this.base = base; // Asigna el parámetro al atributo de la instancia.
        this.altura = altura; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getBase() { // Permite consultar base.
        return base; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setBase(double base) { // Permite modificar base.
        this.base = base; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getAltura() { // Permite consultar altura.
        return altura; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setAltura(double altura) { // Permite modificar altura.
        this.altura = altura; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double calcularArea() { // Método de comportamiento.
        return base * altura; // Multiplica base por altura.
    } // Fin del método.

    public double calcularPerimetro() { // Método de comportamiento.
        return 2 * (base + altura); // Suma los cuatro lados.
    } // Fin del método.
} // Fin de la clase.
