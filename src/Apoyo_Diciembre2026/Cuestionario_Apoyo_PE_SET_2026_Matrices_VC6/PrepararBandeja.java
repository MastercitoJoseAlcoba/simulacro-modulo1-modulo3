package Apoyo_Diciembre2026.Cuestionario_Apoyo_PE_SET_2026_Matrices_VC6;

public class PrepararBandeja {

    public int[][] prepararBandeja(int dimension) {

        int[][] resultado = new int[dimension][dimension];

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {

                if (i == j) {
                    resultado[i][j] = 1;
                }
            }
        }

        return resultado;
    }
}