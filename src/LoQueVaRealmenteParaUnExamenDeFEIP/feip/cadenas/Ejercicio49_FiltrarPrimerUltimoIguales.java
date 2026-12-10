package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;

// Ejercicio 49: Filtrar las cadenas no vacías cuyo primer y último carácter sean iguales, distinguiendo mayúsculas.
public class Ejercicio49_FiltrarPrimerUltimoIguales {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarPrimerUltimoIguales(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // Evitar índices inválidos y comparar el primer y último carácter con ==.
            if (!palabra.isEmpty() && palabra.charAt(0) == palabra.charAt(palabra.length() - 1)) {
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
