package feip.poo.examen.e29; // Identifica el paquete de esta clase.

public class Vehiculo { // Superclase de transporte.
    private final String marca; // Marca del vehículo.
    private int velocidad; // Velocidad mutable.
    public Vehiculo(String marca, int velocidad) { // Inicializa el estado común.
        this.marca = marca; // Guarda la marca.
        this.velocidad = velocidad; // Guarda la velocidad.
    } // Fin del constructor.
    public String getMarca() { // Consulta la marca.
        return marca; // Devuelve el atributo.
    } // Fin del getter.
    public int getVelocidad() { // Consulta la velocidad.
        return velocidad; // Devuelve el atributo.
    } // Fin del getter.
    public void acelerar(int incremento) { // Aumenta la velocidad.
        if (incremento > 0) { // Valida el incremento.
            velocidad += incremento; // Actualiza el estado.
        } // Fin del if.
    } // Fin del método.
    public String descripcion() { // Describe el estado común.
        return marca + ": " + velocidad; // Construye el texto base.
    } // Fin del método.
} // Fin de la clase.
