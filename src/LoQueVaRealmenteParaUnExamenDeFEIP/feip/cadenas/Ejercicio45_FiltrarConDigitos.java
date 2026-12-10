package LoQueVaRealmenteParaUnExamenDeFEIP.feip.cadenas;

import java.util.List;
import java.util.ArrayList;

// Ejercicio 45: Filtrar las cadenas que contengan al menos un dígito del 0 al 9.
public class Ejercicio45_FiltrarConDigitos {
    // public permite acceder al método desde otra clase. List<String> antes del nombre indica que devuelve una lista de cadenas. El parámetro palabras es la lista recibida.
    public List<String> filtrarConDigitos(List<String> palabras) {

        // Declaramos resultado como List<String>, una lista que solo admite cadenas. new ArrayList<>() crea una lista nueva y vacía, independiente de palabras.
        List<String> resultado = new ArrayList<>();

        // El for-each toma un elemento de palabras en cada vuelta y lo guarda en la variable String palabra. No necesitamos un índice.
        for (String palabra : palabras) {
            // Comenzar suponiendo que no hay dígitos.
            boolean tieneDigito = false;
            // Recorrer los caracteres de la palabra.
            for (int i = 0; i < palabra.length(); i++) {
                // Obtener el carácter actual.
                char c = palabra.charAt(i);
                // Verificar que esté entre 0 y 9.
                if (c >= '0' && c <= '9') {
                    // Registrar que se encontró un dígito.
                    tieneDigito = true;
                    // Ya no es necesario revisar más caracteres.
                    break;
                // Cerrar el bloque anterior.
                }
            // Cerrar el bloque anterior.
            }

            // Agregar si se encontró al menos un dígito.
            if (tieneDigito) {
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
