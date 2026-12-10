package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

// Ejercicio 50: Filtrar las cadenas que contengan al menos 2 vocales y tengan más de 5 caracteres. Devolverlas invertidas y en mayúsculas.
public class Ejercicio50_FiltrarVocalesLongitudEInvertir {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarVocalesLongitudEInvertir(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // int vocales = 0 inicia el contador. Se declara dentro del for-each para reiniciarlo en cero con cada nueva palabra.
            int vocales = 0;
            // int i = 0 empieza en el primer carácter. i < palabra.length() evita salir del rango. i++ avanza al siguiente índice después de cada vuelta.
            for (int i = 0; i < palabra.length(); i++) {
                // charAt(i) extrae el carácter de la posición i. Character.toLowerCase lo convierte a minúscula para contar A y a de la misma forma.
                char letra = Character.toLowerCase(palabra.charAt(i));
                // indexOf(letra) busca el carácter dentro de "aeiou". Devuelve -1 si no existe; un índice >= 0 indica que encontramos una vocal.
                if ("aeiou".indexOf(letra) >= 0) {
                    // vocales++ equivale a vocales = vocales + 1. Suma una unidad cuando el carácter actual es vocal.
                    vocales++;
                // Cerrar el bloque anterior.
                }
            // Cerrar el bloque anterior.
            }

            // Exigir ambas condiciones antes de transformar.
            if (vocales >= 2 && palabra.length() > 5) {
                // new StringBuilder(palabra) crea un constructor de texto; reverse() invierte sus caracteres; toString() recupera un String; toUpperCase(Locale.ROOT) lo pasa a mayúsculas y add() lo agrega a resultado.
                resultado.add(new StringBuilder(palabra).reverse().toString().toUpperCase(Locale.ROOT));
            // Fin del if. Si la condición era falsa, se omitió su contenido.
            }
        // Fin del for-each. El bucle continúa con la siguiente palabra si todavía quedan elementos.
        }

        // return resultado termina el método y devuelve la lista filtrada. Está fuera del for para revisar todas las cadenas antes de devolverla.
        return resultado;
    // Fin del método.
    }
}
