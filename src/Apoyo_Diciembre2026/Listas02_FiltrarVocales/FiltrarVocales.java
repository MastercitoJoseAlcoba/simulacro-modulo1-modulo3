package Apoyo_Diciembre2026.Listas02_FiltrarVocales;

import java.util.ArrayList;
import java.util.List;

public class FiltrarVocales {
    public static void main(String[] args) {
        /**
         * Ejercicio 2 — Palabras con A o E
         *
         * Enunciado:
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista que
         * contenga las palabras que tengan al menos una letra a o una letra e.
         *
         * Requisitos:
         * - No distinguir entre mayúsculas y minúsculas.
         * - Debe cumplirse al menos una de las dos condiciones.
         * - Conservar el orden y la escritura original.
         * - No modificar la lista original.
         * - Si ninguna palabra cumple las condiciones, retornar una lista vacía.
         *
         * Firma del método:
         *     public List<String> filtrarVocales(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         *
         *
         *
         *
         */
    }

    public List<String> filtrarVocales(List<String> palabras){

        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras){

            if (palabra.toLowerCase().contains("a") || palabra.toLowerCase().contains("e")){
                nuevaLista.add(palabra);
            }
        }

        return nuevaLista;
    }

}
