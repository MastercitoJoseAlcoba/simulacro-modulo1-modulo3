package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Pelicula { // Define el tipo de objeto Pelicula.
    private String titulo; // Atributo encapsulado: titulo.
    private int minutos; // Atributo encapsulado: minutos.

    public Pelicula(String titulo, int minutos) { // Constructor: inicializa el objeto.
        this.titulo = titulo; // Asigna el parámetro al atributo de la instancia.
        this.minutos = minutos; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitulo() { // Permite consultar titulo.
        return titulo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitulo(String titulo) { // Permite modificar titulo.
        this.titulo = titulo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getMinutos() { // Permite consultar minutos.
        return minutos; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setMinutos(int minutos) { // Permite modificar minutos.
        this.minutos = minutos; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean esLarga() { // Método de comportamiento.
        return minutos >= 120; // Considera larga una película de dos horas o más.
    } // Fin del método.
} // Fin de la clase.
