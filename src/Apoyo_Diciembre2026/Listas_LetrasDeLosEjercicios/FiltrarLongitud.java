package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class FiltrarLongitud {

    public List<String> filtrarLongitud(List<String> palabras) {

        List<String> nuevaLista = new ArrayList<>();

        for (String palabra : palabras) {
            if (palabra.length() >= 5) {
                nuevaLista.add(palabra);
            }
        }

        return nuevaLista;
    }
}