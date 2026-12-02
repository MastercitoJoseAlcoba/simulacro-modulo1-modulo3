public class InvertirModificar {

    public int[] invertirModificar(int[] numeros) {

        int[] resultado = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {

            resultado[i] = numeros[numeros.length - 1 - i];

            resultado[i] = (resultado[i] % 2 == 0)
                    ? resultado[i] * 2
                    : resultado[i] * 3;
        }

        return resultado;
    }
}
