package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class Email implements Notificable { // Implementación para correo.
    private final String destinatario; // Guarda la dirección.
    public Email(String destinatario) { // Inicializa el objeto.
        this.destinatario = destinatario; // Asigna la dirección.
    } // Fin del constructor.
    @Override // Implementa el contrato de la interfaz.
    public String enviar(String mensaje) { // Construye la notificación simulada.
        return "Email a " + destinatario + ": " + mensaje; // Devuelve el texto, no envía correo real.
    } // Fin del método.
} // Fin de la clase.
