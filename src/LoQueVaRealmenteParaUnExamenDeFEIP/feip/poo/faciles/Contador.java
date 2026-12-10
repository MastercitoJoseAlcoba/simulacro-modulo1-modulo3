package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Contador { // Define el tipo de objeto Contador.
    private int valor; // Atributo encapsulado: valor.

    public Contador(int valor) { // Constructor: inicializa el objeto.
        this.valor = valor; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public int getValor() { // Permite consultar valor.
        return valor; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void incrementar() { // Método de comportamiento.
        valor++; // Aumenta el valor en una unidad.
    } // Fin del método.

    public void decrementar() { // Método de comportamiento.
        valor--; // Disminuye el valor en una unidad.
    } // Fin del método.

    public void reiniciar() { // Método de comportamiento.
        valor = 0; // Restablece el contador.
    } // Fin del método.
} // Fin de la clase.
