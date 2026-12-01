package Apoyo_Diciembre2026.MatricesAvanzadas;

public class RotacionMatriz {

    public static int[][] rotarMatriz90(int[][] matriz) {

        // Validar matriz nula o vacía.
        if (matriz == null || matriz.length == 0) {

            return null;
        }

        // Obtener la dimensión de la matriz.
        int n = matriz.length;

        // Validar que todas las filas tengan tamaño n.
        // De esta manera comprobamos que sea cuadrada.
        for (int[] fila : matriz) {

            if (fila == null || fila.length != n) {

                return null;
            }
        }

        // Crear una nueva matriz cuadrada.
        int[][] resultado = new int[n][n];

        // FOR EXTERNO: recorre las filas.
        for (int i = 0; i < n; i++) {

            // FOR INTERNO: recorre las columnas.
            for (int j = 0; j < n; j++) {

                // j se convierte en la nueva fila.
                // n - 1 - i se convierte en la nueva columna.
                resultado[j][n - 1 - i] = matriz[i][j];
            }
        }

        // Retornar la matriz rotada.
        return resultado;
    }

    // MÉTODO PARA IMPRIMIR LA MATRIZ.

    public static void imprimirMatriz(int[][] matriz) {

        // Validar que la matriz no sea nula.
        if (matriz == null) {

            System.out.println("null");
            return;
        }

        // FOR EXTERNO: recorre las filas.
        for (int i = 0; i < matriz.length; i++) {

            // FOR INTERNO: recorre las columnas.
            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j]);

                // Evitar un espacio al final de la fila.
                if (j < matriz[i].length - 1) {

                    System.out.print(" ");
                }
            }

            // Salto de línea al finalizar cada fila.
            System.out.println();
        }
    }
}