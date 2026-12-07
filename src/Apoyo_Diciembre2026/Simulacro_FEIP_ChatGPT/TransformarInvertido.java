package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

public class TransformarInvertido {

    public int[] transformarInvertido(int[] numeros) {

        if (numeros == null) {
            return null;
        }

        int[] resultado = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {

            int valor = numeros[numeros.length - 1 - i];

            if (valor < 0) {
                valor = Math.abs(valor);

            } else if (valor % 2 == 0) {
                valor = valor * 2;

            } else {
                valor = valor * 3;
            }

            resultado[i] = valor;
        }

        return resultado;
    }
}