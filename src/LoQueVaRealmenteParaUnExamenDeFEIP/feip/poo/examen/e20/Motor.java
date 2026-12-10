package feip.poo.examen.e20; // Identifica el paquete de esta clase.

public class Motor { // Componente del vehículo.
    private boolean encendido; // Estado interno del motor.
    public Motor(boolean encendido) { // Recibe el estado inicial.
        this.encendido = encendido; // Guarda el estado.
    } // Fin del constructor.
    public boolean isEncendido() { // Consulta el estado.
        return encendido; // Devuelve true si está encendido.
    } // Fin del getter.
    public void encender() { // Cambia el estado.
        encendido = true; // Enciende el motor.
    } // Fin del método.
    public void apagar() { // Cambia el estado.
        encendido = false; // Apaga el motor.
    } // Fin del método.
} // Fin de la clase.
