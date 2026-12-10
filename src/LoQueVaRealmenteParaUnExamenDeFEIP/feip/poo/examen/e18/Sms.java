package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class Sms implements Notificable { // Implementación para SMS.
    private final String destinatario; // Guarda el número.
    public Sms(String destinatario) { // Inicializa el objeto.
        this.destinatario = destinatario; // Asigna el número.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public String enviar(String mensaje) { // Construye el texto simulado.
        return "SMS a " + destinatario + ": " + mensaje; // Devuelve el mensaje formateado.
    } // Fin del método.
} // Fin de la clase.
