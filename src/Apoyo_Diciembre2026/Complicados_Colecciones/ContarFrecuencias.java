package Apoyo_Diciembre2026.Complicados_Colecciones;

import java.util.*;

public class ContarFrecuencias {

    public static Map<String, Integer> contarFrecuencias(List<String> palabras) {

        Map<String, Integer> frecuencias = new LinkedHashMap<>();

        for (String palabra : palabras) {

            if (frecuencias.containsKey(palabra)) {

                frecuencias.put(palabra, frecuencias.get(palabra) + 1);

            } else {

                frecuencias.put(palabra, 1);
            }
        }

        return frecuencias;
    }
}