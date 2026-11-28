package Apoyo_Diciembre2026.Listas01_FiltrarLongitud;

import java.util.ArrayList;
import java.util.List;

public class FiltrarLongitud {
    public static void main(String[] args) {
        /**
         * Ejercicio 1 — Filtrar palabras por longitud
         *
         * Enunciado:
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista que
         * contenga únicamente las palabras que tengan cinco o más caracteres.
         *
         * Requisitos:
         * - Conservar el orden original de las palabras.
         * - Conservar la escritura original.
         * - No modificar la lista original.
         * - Si ninguna palabra cumple la condición, retornar una lista vacía.
         *
         * Firma del método:
         * public List<String> filtrarLongitud(List<String> palabras) {
         *        // Completar código aquí.
         * }
         *
         */

    }

    public List<String> filtrarLongitud(List<String> palabras){
        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras){
            if (palabra.length() >= 5){
                nuevaLista.add(palabra);
            }
        }


        return nuevaLista;
    }

}
