package Apoyo_Diciembre2026.Listas05_TransformarPalabras;

import java.util.ArrayList;
import java.util.List;

public class TransformarPalabras {
    public static void main(String[] args) {
        /**
         * Ejercicio 5 — Filtrar y transformar palabras
         *
         * Enunciado
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista que contenga únicamente las palabras que tengan más de cuatro caracteres y que contengan al menos una letra a.
         *
         * Las palabras que cumplan ambas condiciones deberán almacenarse completamente en mayúsculas.
         *
         * Requisitos
         * - No distinguir entre mayúsculas y minúsculas al buscar la letra a.
         * - Ambas condiciones deben cumplirse.
         * - Convertir a mayúsculas las palabras seleccionadas.
         * - Conservar el orden original.
         * - No modificar la lista original.
         * - Si ninguna palabra cumple las condiciones, retornar una lista vacía.
         *
         * Firma del método
         * public List<String> transformarPalabras(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         */

    }

    public List<String> transformarPalabras(List<String> palabras) {

        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras){

            String minuscula = palabra.toLowerCase();

            if (palabra.length() > 4 && minuscula.contains("a")){
                nuevaLista.add(palabra.toUpperCase());
            }
        }

        return nuevaLista;
    }


}
