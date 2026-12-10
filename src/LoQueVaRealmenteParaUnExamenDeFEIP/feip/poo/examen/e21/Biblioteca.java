package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e21; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Implementación de lista mutable.
import java.util.List; // Interfaz List.
public class Biblioteca { // Administra varios libros.
    private final List<Libro> libros = new ArrayList<>(); // Crea la colección interna.
    public void agregar(Libro libro) { // Recibe un objeto Libro.
        libros.add(libro); // Almacena la referencia.
    } // Fin del método.
    public List<Libro> buscarPorAutor(String autor) { // Filtra los libros por autor.
        List<Libro> resultado = new ArrayList<>(); // Crea una lista independiente.
        for (Libro libro : libros) { // Recorre los objetos almacenados.
            if (libro.getAutor().equalsIgnoreCase(autor)) { // Compara textos sin distinguir mayúsculas.
                resultado.add(libro); // Agrega el libro coincidente.
            } // Fin del if.
        } // Fin del recorrido.
        return resultado; // Entrega la nueva lista.
    } // Fin del método.
    public int cantidad() { // Consulta el tamaño de la biblioteca.
        return libros.size(); // Devuelve la cantidad de elementos.
    } // Fin del método.
} // Fin de la clase.
