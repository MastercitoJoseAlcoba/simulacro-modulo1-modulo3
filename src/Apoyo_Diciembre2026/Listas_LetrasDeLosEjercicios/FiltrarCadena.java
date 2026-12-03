package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class FiltrarCadena {

    public List<String> filtrarPalabras(List<String> palabras) {

        List<String> resultado = new ArrayList<>();

        for (String palabra : palabras) {

            String minuscula = palabra.toLowerCase();

            if (minuscula.contains("a") && minuscula.contains("e")) {

                resultado.add(palabra);
            }
        }

        return resultado;
    }
}