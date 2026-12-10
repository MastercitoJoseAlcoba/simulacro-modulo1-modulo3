package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;

// Ejercicio 44: Filtrar las cadenas no vacías que contengan únicamente dígitos del 0 al 9.
public class Ejercicio44_FiltrarSoloDigitos {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarSoloDigitos(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // Una cadena vacía no cuenta como una cadena de dígitos.
            boolean soloDigitos = !palabra.isEmpty();
            // Recorrer cada carácter por índice.
            for (int i = 0; i < palabra.length(); i++) {
                // Obtener el carácter actual.
                char c = palabra.charAt(i);
                // Detectar cualquier carácter fuera del rango 0-9.
                if (c < '0' || c > '9') {
                    // Marcar que no cumple la condición.
                    soloDigitos = false;
                    // Dejar de recorrer esta palabra.
                    break;
                // Cerrar el bloque anterior.
                }
            // Cerrar el bloque anterior.
            }

            // Aceptar si la bandera sigue siendo verdadera.
            if (soloDigitos) {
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
