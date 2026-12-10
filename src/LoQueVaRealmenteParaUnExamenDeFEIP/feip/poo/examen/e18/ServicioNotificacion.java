package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class ServicioNotificacion { // Trabaja con la interfaz, no con tipos concretos.
    public String notificar(Notificable canal, String mensaje) { // Recibe cualquier canal compatible.
        return canal.enviar(mensaje); // Delega al objeto real mediante polimorfismo.
    } // Fin del método.
} // Fin de la clase.
