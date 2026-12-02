package Apoyo_Diciembre2026.FEIP_Arrays_Invertidos;

public class InvertirModificar {

    public int[] invertirModificar(int[] numeros) {

        int[] resultado = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {

            resultado[i] = numeros[numeros.length - 1 - i];

            if (resultado[i] % 2 == 0) {

                resultado[i] = resultado[i] * 2;

            } else {

                resultado[i] = resultado[i] * 3;
            }
        }

        return resultado;
    }
}
