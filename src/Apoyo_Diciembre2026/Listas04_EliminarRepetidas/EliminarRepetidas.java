package Apoyo_Diciembre2026.Listas04_EliminarRepetidas;

import java.util.ArrayList;
import java.util.List;

public class EliminarRepetidas {
    public static void main(String[] args) {
        /**
         * Ejercicio 4 — Eliminar palabras repetidas
         *
         * Enunciado
         * Dada una lista de cadenas de texto llamada palabras, implementar un método que retorne una nueva lista sin
         * palabras repetidas, conservando únicamente la primera aparición de cada palabra.
         *
         * Requisitos
         * - Distinguir entre mayúsculas y minúsculas.
         * - Conservar el orden de la primera aparición.
         * - No modificar la lista original.
         * - No utilizar Set.
         * - Si la lista original está vacía, retornar una lista vacía.
         *
         * Firma del método
         * public List<String> eliminarRepetidas(List<String> palabras) {
         *     // Completar código aquí.
         * }
         *
         */
    }

    public List<String> eliminarRepetidas(List<String> palabras){

        // Retornar nueva lista
        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras) {

            if (!nuevaLista.contains(palabra)) {
                nuevaLista.add(palabra);
            }
        }

        return nuevaLista;
    }
}
