package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public abstract class Recurso implements Prestable { // Base abstracta con estado común.
    private final String titulo; // Título inmutable.
    private boolean prestado = false; // Estado inicial disponible.
    public Recurso(String titulo) { // Inicializa el recurso.
        this.titulo = titulo; // Guarda el título.
    } // Fin del constructor.
    public String getTitulo() { // Consulta el título.
        return titulo; // Devuelve el dato.
    } // Fin del getter.
    public boolean isPrestado() { // Consulta disponibilidad.
        return prestado; // Devuelve el estado actual.
    } // Fin del getter.
    @Override // Implementa la interfaz.
    public boolean prestar() { // Intenta prestar el recurso.
        if (prestado) { // Comprueba si ya fue prestado.
            return false; // Rechaza un segundo préstamo.
        } // Fin del if.
        prestado = true; // Marca el recurso ocupado.
        return true; // Confirma el préstamo.
    } // Fin del método.
    @Override // Implementa la interfaz.
    public void devolver() { // Restablece disponibilidad.
        prestado = false; // Marca el recurso disponible.
    } // Fin del método.
    public abstract int diasPrestamo(); // Cada subtipo define su plazo.
} // Fin de la clase abstracta.
