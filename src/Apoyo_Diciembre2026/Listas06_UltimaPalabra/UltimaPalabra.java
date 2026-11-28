package Apoyo_Diciembre2026.Listas06_UltimaPalabra;

import java.util.List;

public class UltimaPalabra {
    public static void main(String[] args) {
        /**
         * Ejercicio 6 — Encontrar la última palabra válida
         *
         * Enunciado:
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que encuentre y retorne la última
         * palabra que contenga al menos una letra a y una letra e.
         *
         * Requisitos:
         * - No distinguir entre mayúsculas y minúsculas.
         * - Retornar la palabra conservando su escritura original.
         * - Si ninguna palabra cumple ambas condiciones, retornar "No encontrada".
         * - No modificar la lista original.
         * - Realizar el recorrido desde la última posición hacia la primera.
         *
         * Firma del método:
         * public List<String> palabrasUnicas(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         */

    }

    public String ultimaPalabra(List<String> palabras){

        for (int i = palabras.size() - 1; i >= 0; i--) {

            String palabra = palabras.get(i).toLowerCase();

            if (palabras.contains("a") && palabras.contains("e")) {
                return palabras.get(i);
            }
        }

        return "No encontrada";
    }
}

