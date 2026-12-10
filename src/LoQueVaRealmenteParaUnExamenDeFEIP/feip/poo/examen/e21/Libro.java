package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e21; // Identifica el paquete de esta clase.

public class Libro { // Modelo inmutable de un libro.
    private final String titulo; // Título almacenado.
    private final String autor; // Autor almacenado.
    public Libro(String titulo, String autor) { // Inicializa los datos.
        this.titulo = titulo; // Guarda el título.
        this.autor = autor; // Guarda el autor.
    } // Fin del constructor.
    public String getTitulo() { // Consulta el título.
        return titulo; // Devuelve el dato.
    } // Fin del getter.
    public String getAutor() { // Consulta el autor.
        return autor; // Devuelve el dato.
    } // Fin del getter.
} // Fin de la clase.
