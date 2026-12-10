package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public class Libro extends Recurso { // Recurso de tipo libro.
    public Libro(String titulo) { // Recibe el título.
        super(titulo); // Inicializa el estado heredado.
    } // Fin del constructor.
    @Override // Define el plazo específico.
    public int diasPrestamo() { // Consulta el plazo del libro.
        return 14; // Los libros se prestan 14 días.
    } // Fin del método.
} // Fin de la clase.
