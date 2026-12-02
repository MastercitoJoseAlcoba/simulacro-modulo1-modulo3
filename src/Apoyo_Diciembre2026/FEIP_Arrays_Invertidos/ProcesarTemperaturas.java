package Apoyo_Diciembre2026.FEIP_Arrays_Invertidos;

public class ProcesarTemperaturas {

    public int[] procesarTemperaturas(int[] temperaturas) {

        int[] resultado = new int[temperaturas.length];

        for (int i = 0; i < temperaturas.length; i++) {

            resultado[i] = temperaturas[temperaturas.length - 1 - i];

            resultado[i] = (resultado[i] - 32) * 5 / 9;
        }

        return resultado;
    }
}
