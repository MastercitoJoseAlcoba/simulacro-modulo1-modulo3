package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.ArrayList;
import java.util.List;

public class ProcesarTemperaturasLista {

    public static void main(String[] args) {

        List<Integer> temperaturas = List.of(0, 10, 20, 30);

        System.out.println(procesarTemperaturas(temperaturas));
    }

    public static List<Integer> procesarTemperaturas(List<Integer> temperaturas) {

        List<Integer> resultado = new ArrayList<>();

        for (int i = 0; i < temperaturas.size(); i++) {

            int temperatura = temperaturas.get(temperaturas.size() - 1 - i);

            resultado.add(temperatura * 9 / 5 + 32);
        }

        return resultado;
    }
}