package feip.poo.examen.e26; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Implementación de lista.
import java.util.List; // Interfaz de colección ordenada.
public class Pedido { // Agrupa líneas de compra.
    private final List<LineaPedido> lineas = new ArrayList<>(); // Guarda las líneas internamente.
    public void agregar(LineaPedido linea) { // Recibe una línea inmutable.
        lineas.add(linea); // Añade la referencia a la colección.
    } // Fin del método.
    public double total() { // Calcula el total de todas las líneas.
        double suma = 0; // Acumula subtotales.
        for (LineaPedido linea : lineas) { // Recorre las líneas.
            suma += linea.subtotal(); // Delega el cálculo de cada subtotal.
        } // Fin del for.
        return suma; // Devuelve la suma.
    } // Fin del método.
    public int cantidadLineas() { // Consulta el número de líneas.
        return lineas.size(); // Devuelve el tamaño.
    } // Fin del método.
} // Fin de la clase.
