package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public class Revista extends Recurso { // Recurso de tipo revista.
    public Revista(String titulo) { // Recibe el título.
        super(titulo); // Inicializa el estado heredado.
    } // Fin del constructor.
    @Override // Define el plazo específico.
    public int diasPrestamo() { // Consulta el plazo de la revista.
        return 7; // Las revistas se prestan 7 días.
    } // Fin del método.
} // Fin de la clase.
