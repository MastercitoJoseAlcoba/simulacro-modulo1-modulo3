package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class EliminarDuplicados {

    public List<Integer> eliminarDuplicados(List<Integer> numeros) {

        List<Integer> nuevaLista = new ArrayList<>();

        for (int numero : numeros) {

            if (!nuevaLista.contains(numero)) {
                nuevaLista.add(numero);
            }
        }

        return nuevaLista;
    }
}