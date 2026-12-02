package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class ParesDuplicados {

    public static List<Integer> obtenerParesDuplicados(List<Integer> numeros) {

        List<Integer> nuevaLista = new ArrayList<>();

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                nuevaLista.add(numero * 2);
            }
        }

        return nuevaLista;
    }
}