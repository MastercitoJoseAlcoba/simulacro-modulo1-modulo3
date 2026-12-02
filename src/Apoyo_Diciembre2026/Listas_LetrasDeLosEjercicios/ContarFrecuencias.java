package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class ContarFrecuencias {

    public static Map<String, Integer> contarFrecuencias(List<String> palabras) {

        Map<String, Integer> frecuencias = new LinkedHashMap<>();

        for (String palabra : palabras) {
            frecuencias.put(palabra, frecuencias.getOrDefault(palabra, 0) + 1);
        }

        return frecuencias;
    }
}