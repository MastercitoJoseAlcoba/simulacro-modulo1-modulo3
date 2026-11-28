package Apoyo_Diciembre2026.Listas07_PalabrasUnicas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PalabrasUnicas {
    public static void main(String[] args) {
        /**
         * Ejercicio 7 — Palabras que aparecen una sola vez
         *
         * Enunciado
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista que contenga exclusivamente las palabras que aparecen exactamente una vez en la lista original.
         *
         * Las palabras que aparezcan dos o más veces deberán quedar excluidas del resultado.
         *
         * Requisitos
         * - Distinguir entre mayúsculas y minúsculas.
         * - Conservar el orden original de las palabras.
         * - Conservar la escritura original.
         * - No modificar la lista original.
         * - Si ninguna palabra aparece exactamente una vez, retornar una lista vacía.
         *
         * Firma del método
         * public List<String> palabrasUnicas(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         */

    }

    public List<String> palabrasUnicas(List<String> palabras){

        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras) {

            if (Collections.frequency(palabras, palabra) == 1) {
                nuevaLista.add(palabra);
            }

        }

        return nuevaLista;
    }
}
