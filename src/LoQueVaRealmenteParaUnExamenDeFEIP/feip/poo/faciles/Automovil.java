package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Automovil { // Define el tipo de objeto Automovil.
    private String marca; // Atributo encapsulado: marca.
    private int velocidad; // Atributo encapsulado: velocidad.

    public Automovil(String marca, int velocidad) { // Constructor: inicializa el objeto.
        this.marca = marca; // Asigna el parámetro al atributo de la instancia.
        this.velocidad = velocidad; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getMarca() { // Permite consultar marca.
        return marca; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setMarca(String marca) { // Permite modificar marca.
        this.marca = marca; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getVelocidad() { // Permite consultar velocidad.
        return velocidad; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void acelerar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Solo acepta incrementos positivos.
            velocidad += cantidad; // Aumenta la velocidad.
        } // Fin de la condición.
    } // Fin del método.

    public void frenar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Solo acepta decrementos positivos.
            velocidad = Math.max(0, velocidad - cantidad); // Evita velocidades negativas.
        } // Fin de la condición.
    } // Fin del método.
} // Fin de la clase.
