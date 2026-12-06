package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

import java.util.List;
import java.util.ArrayList;

public class ProcesarLista {

    public List<Integer> procesarLista(List<Integer> numeros) {

        List<Integer> resultado = new ArrayList<>();

        for (int numero : numeros) {

            if (numero > 0) {

                resultado.add(numero);

                if (numero % 2 == 0) {

                    resultado.add(numero);
                }
            }
        }

        return resultado;
    }
}