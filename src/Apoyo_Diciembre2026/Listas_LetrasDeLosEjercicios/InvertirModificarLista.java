package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class InvertirModificarLista {

    public List<Integer> invertirModificar(List<Integer> numeros) {

        List<Integer> nuevaLista = new ArrayList<>();

        for (int i = numeros.size() - 1; i >= 0; i--) {

            int numero = numeros.get(i);

            if (numero % 2 == 0) {
                nuevaLista.add(numero * 2);
            } else {
                nuevaLista.add(numero * 3);
            }
        }

        return nuevaLista;
    }
}