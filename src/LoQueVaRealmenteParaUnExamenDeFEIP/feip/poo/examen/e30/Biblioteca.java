package feip.poo.examen.e30; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Lista mutable.
import java.util.List; // Interfaz List.
public class Biblioteca { // Administra recursos heterogéneos.
    private final List<Recurso> recursos = new ArrayList<>(); // Colección privada de recursos.
    public void agregar(Recurso recurso) { // Recibe cualquier subtipo de Recurso.
        recursos.add(recurso); // Agrega el objeto a la colección.
    } // Fin del método.
    public List<Recurso> disponibles() { // Filtra recursos libres.
        List<Recurso> resultado = new ArrayList<>(); // Crea una lista nueva.
        for (Recurso recurso : recursos) { // Recorre los recursos en orden.
            if (!recurso.isPrestado()) { // Selecciona los no prestados.
                resultado.add(recurso); // Agrega la referencia al resultado.
            } // Fin del if.
        } // Fin del for.
        return resultado; // Devuelve la lista filtrada.
    } // Fin del método.
    public boolean prestarPorTitulo(String titulo) { // Busca y presta por título.
        for (Recurso recurso : recursos) { // Recorre la colección.
            if (recurso.getTitulo().equalsIgnoreCase(titulo) && !recurso.isPrestado()) { // Verifica título y disponibilidad.
                return recurso.prestar(); // Presta la primera coincidencia disponible.
            } // Fin del if.
        } // Fin del for.
        return false; // No se encontró una coincidencia disponible.
    } // Fin del método.
} // Fin de la clase.
