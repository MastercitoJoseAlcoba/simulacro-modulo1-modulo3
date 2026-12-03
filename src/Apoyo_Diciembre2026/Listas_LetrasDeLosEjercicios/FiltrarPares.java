package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class FiltrarPares {

    public List<Integer> filtrarPares(List<Integer> numeros) {

        List<Integer> nuevaLista = new ArrayList<>();

        for (int numero : numeros) {

            if (numero % 2 == 0) {
                nuevaLista.add(numero);
            }
        }

        return nuevaLista;
    }
}