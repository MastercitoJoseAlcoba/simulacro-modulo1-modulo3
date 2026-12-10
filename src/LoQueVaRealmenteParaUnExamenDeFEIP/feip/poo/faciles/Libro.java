package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Libro { // Define el tipo de objeto Libro.
    private String titulo; // Atributo encapsulado: titulo.
    private boolean prestado; // Atributo encapsulado: prestado.

    public Libro(String titulo, boolean prestado) { // Constructor: inicializa el objeto.
        this.titulo = titulo; // Asigna el parámetro al atributo de la instancia.
        this.prestado = prestado; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitulo() { // Permite consultar titulo.
        return titulo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitulo(String titulo) { // Permite modificar titulo.
        this.titulo = titulo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean getPrestado() { // Permite consultar prestado.
        return prestado; // Devuelve el valor almacenado.
    } // Fin del getter.

    public boolean prestar() { // Método de comportamiento.
        if (prestado) { // Comprueba si ya está ocupado.
            return false; // No permite un segundo préstamo.
        } // Fin de la condición.
        prestado = true; // Marca el libro como prestado.
        return true; // Confirma el préstamo.
    } // Fin del método.

    public void devolver() { // Método de comportamiento.
        prestado = false; // Marca el libro como disponible.
    } // Fin del método.
} // Fin de la clase.
