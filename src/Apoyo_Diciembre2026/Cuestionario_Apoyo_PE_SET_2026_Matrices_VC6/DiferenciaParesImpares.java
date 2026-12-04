package Apoyo_Diciembre2026.Cuestionario_Apoyo_PE_SET_2026_Matrices_VC6;

public class DiferenciaParesImpares {

    public int diferenciaParesImpares(int[][] matriz) {

        int sumaPares = 0;
        int sumaImpares = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (j % 2 == 0) {
                    sumaPares += matriz[i][j];
                }

                if (i % 2 != 0) {
                    sumaImpares += matriz[i][j];
                }
            }
        }

        return Math.abs(sumaPares - sumaImpares);
    }
}