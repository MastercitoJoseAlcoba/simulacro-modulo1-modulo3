package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

// Ejercicio 20: Filtrar las cadenas que contengan "java", sin distinguir mayúsculas y minúsculas.
public class Ejercicio20_FiltrarJavaSinMayusculas {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarJavaSinMayusculas(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // toLowerCase(Locale.ROOT) crea una cadena en minúsculas sin modificar la original. Locale.ROOT evita depender de la configuración regional.
            String normalizada = palabra.toLowerCase(Locale.ROOT);

            // contains("java") devuelve true si el texto java aparece en la cadena normalizada a minúsculas, en cualquier posición.
            if (normalizada.contains("java")) {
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
