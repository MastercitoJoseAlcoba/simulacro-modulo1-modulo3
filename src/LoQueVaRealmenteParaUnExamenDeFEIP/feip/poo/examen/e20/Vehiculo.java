package feip.poo.examen.e20; // Identifica el paquete de esta clase.

public class Vehiculo { // Objeto compuesto por un motor.
    private final String marca; // Identifica el vehículo.
    private final Motor motor; // Referencia privada al componente propio.
    public Vehiculo(String marca, boolean motorEncendido) { // Inicializa el vehículo.
        this.marca = marca; // Guarda la marca.
        this.motor = new Motor(motorEncendido); // Crea su propio motor.
    } // Fin del constructor.
    public void arrancar() { // Ordena arrancar.
        motor.encender(); // Delega el trabajo al componente.
    } // Fin del método.
    public void detener() { // Ordena detener.
        motor.apagar(); // Delega al componente.
    } // Fin del método.
    public String estado() { // Consulta el estado actual.
        if (motor.isEncendido()) { // Comprueba el estado del motor.
            return marca + ": encendido"; // Devuelve el estado activo.
        } // Fin de la condición.
        return marca + ": apagado"; // Devuelve el estado inactivo.
    } // Fin del método.
} // Fin de la clase.
