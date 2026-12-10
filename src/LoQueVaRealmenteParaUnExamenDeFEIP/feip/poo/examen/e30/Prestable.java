package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public interface Prestable { // Contrato para elementos que se prestan.
    boolean prestar(); // Informa si se pudo realizar el préstamo.
    void devolver(); // Restablece la disponibilidad.
} // Fin de la interfaz.
