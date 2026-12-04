package Apoyo_Diciembre2026.Cuestionario_Apoyo_PE_SET_2026_Matrices_VC6;

public class GenerarColumnas {

    public void generarColumnas(int dimension) {

        int[][] resultado = new int[dimension][dimension];

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {

                // Resuelve la lógica para llenar las columnas extremas con el valor 7
                if (j == 0 || j == dimension - 1) {
                    resultado[i][j] = 7;
                }

                System.out.print(resultado[i][j]);

                // Agregar un espacio entre los elementos de la misma fila
                if (j < dimension - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

    }

}