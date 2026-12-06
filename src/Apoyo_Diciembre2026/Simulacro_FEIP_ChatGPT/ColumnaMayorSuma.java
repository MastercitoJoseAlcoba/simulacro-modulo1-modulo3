package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

public class ColumnaMayorSuma {

    public int columnaMayorSuma(int[][] matriz) {

        if (matriz == null ||
            matriz.length == 0 ||
            matriz[0].length == 0) {

            return -1;
        }

        int mayorSuma = Integer.MIN_VALUE;
        int columnaMayor = 0;

        for (int j = 0; j < matriz[0].length; j++) {

            int suma = 0;

            for (int i = 0; i < matriz.length; i++) {

                suma += matriz[i][j];
            }

            if (suma > mayorSuma) {

                mayorSuma = suma;
                columnaMayor = j;
            }
        }

        return columnaMayor;
    }
}