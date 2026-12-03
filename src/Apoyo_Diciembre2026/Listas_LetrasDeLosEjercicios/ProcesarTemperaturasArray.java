package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.Arrays;

public class ProcesarTemperaturasArray {

    public static void main(String[] args) {

        int[] temperaturas = {0, 10, 20, 30};

        System.out.println(Arrays.toString(procesarTemperaturas(temperaturas)));
    }

    public static int[] procesarTemperaturas(int[] temperaturas) {

        int[] resultado = new int[temperaturas.length];

        for (int i = 0; i < temperaturas.length; i++) {

            int temperatura = temperaturas[temperaturas.length - 1 - i];

            resultado[i] = temperatura * 9 / 5 + 32;
        }

        return resultado;
    }
}