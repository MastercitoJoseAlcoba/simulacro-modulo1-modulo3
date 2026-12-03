package Apoyo_Diciembre2026.Complicados_Colecciones;

public class OrdenarBurbuja {

    public static int[] ordenarBurbuja(int[] numeros) {

        int[] resultado = numeros.clone();

        for (int i = 0; i < resultado.length - 1; i++) {
            for (int j = 0; j < resultado.length - 1 - i; j++) {

                if (resultado[j] > resultado[j + 1]) {

                    int aux = resultado[j];
                    resultado[j] = resultado[j + 1];
                    resultado[j + 1] = aux;
                }
            }
        }

        return resultado;
    }
}