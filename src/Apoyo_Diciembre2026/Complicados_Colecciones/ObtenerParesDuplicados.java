package Apoyo_Diciembre2026.Complicados_Colecciones;

import java.util.*;

public class ObtenerParesDuplicados {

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