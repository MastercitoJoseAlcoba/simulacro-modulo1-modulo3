package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;

// Ejercicio 47: Filtrar las cadenas que tengan más vocales que consonantes (solo letras a-z, sin distinguir mayúsculas).
public class Ejercicio47_FiltrarMasVocalesQueConsonantes {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarMasVocalesQueConsonantes(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // Inicializar el contador de vocales.
            int vocales = 0;
            // Inicializar el contador de consonantes.
            int consonantes = 0;
            // Recorrer todos los caracteres.
            for (int i = 0; i < palabra.length(); i++) {
                // Obtener el carácter actual en minúscula.
                char c = Character.toLowerCase(palabra.charAt(i));
                // Comprobar que sea una vocal.
                if ("aeiou".indexOf(c) >= 0) {
                    // Contar la vocal.
                    vocales++;
                // Si no es vocal, comprobar que sea una letra a-z.
                } else if (c >= 'a' && c <= 'z') {
                    // Contar la consonante; ignorar los demás caracteres.
                    consonantes++;
                // Cerrar el bloque anterior.
                }
            // Cerrar el bloque anterior.
            }

            // Comparar los dos contadores; los empates no pasan el filtro.
            if (vocales > consonantes) {
                // add(palabra) incorpora la cadena actual al final de resultado. Solo se ejecuta cuando el if es verdadero; la lista original no cambia.
                resultado.add(palabra);
            // Fin del if. Si la condición era falsa, se omitió su contenido.
            }
        // Fin del for-each. El bucle continúa con la siguiente palabra si todavía quedan elementos.
        }

        // return resultado termina el método y devuelve la lista filtrada. Está fuera del for para revisar todas las cadenas antes de devolverla.
        return resultado;
    // Fin del método.
    }
}
