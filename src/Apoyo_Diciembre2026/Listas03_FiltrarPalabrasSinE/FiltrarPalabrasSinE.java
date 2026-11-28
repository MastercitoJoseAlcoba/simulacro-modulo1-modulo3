package Apoyo_Diciembre2026.Listas03_FiltrarPalabrasSinE;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FiltrarPalabrasSinE {
    public static void main(String[] args) {
        /**
         * Ejercicio 3 — Palabras con A pero sin E
         *
         * Enunciado
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista que
         * contenga únicamente las palabras que tengan al menos una letra a, pero que no contengan ninguna letra e.
         *
         * Requisitos
         * - No distinguir entre mayúsculas y minúsculas.
         * - Ambas condiciones deben cumplirse.
         * - Conservar el orden y la escritura original.
         * - No modificar la lista original.
         * - Si ninguna palabra cumple las condiciones, retornar una lista vacía.
         *
         * Firma del método
         * public List<String> filtrarSinE(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         *
         *
         *
         *
         */

    }

    public List<String> filtrarPalabrasSinE(List<String> palabras) {

        List<String> resultado = new ArrayList<>();

        for (String palabra : palabras) {

            String minuscula = palabra.toLowerCase();
            if (minuscula.contains("a") && !palabra.contains("e")) {
                resultado.add(palabra);
            }
        }

        return resultado;
    }
}
