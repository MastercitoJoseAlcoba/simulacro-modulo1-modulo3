package Apoyo_Septiembre2026.coderunners_sep_2026;

import java.util.ArrayList;
import java.util.List;

public class ProcesarTemperaturasHechoPorMi {
    public static void main(String[] args) {
        int[] nuevaLista = procesarTemperaturasHechoPorMi(new ArrayList<>());

    }

    public static int[] procesarTemperaturasHechoPorMi(List<Integer> temperaturas) {

    int[] nuevaLista = new int[temperaturas.size()];

    for(int i = 0; i<temperaturas.size();i++){

        int temperatura = temperaturas.get(temperaturas.size() - 1 - i);

        nuevaLista[i] = temperatura * 5 / 9 + 32;
    }
        return nuevaLista;
    }
}


