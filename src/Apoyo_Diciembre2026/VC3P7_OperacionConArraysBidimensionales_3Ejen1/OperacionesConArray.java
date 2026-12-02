package Apoyo_Diciembre2026.VC3P7_OperacionConArraysBidimensionales_3Ejen1;

public class OperacionesConArray {

    // 1. Sumar todos los elementos de una matriz
    public static int sumaElementosMatriz(int[][] matriz) {

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                suma += matriz[i][j];
            }
        }

        return suma;
    }

    // 2. Sumar dos matrices
    public static int[][] sumarMatrices(int[][] matriz1, int[][] matriz2) {

        int[][] resultado = new int[matriz1.length][matriz1[0].length];

        for (int i = 0; i < matriz1.length; i++) {

            for (int j = 0; j < matriz1[i].length; j++) {

                resultado[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }

        return resultado;
    }

    // 3. Imprimir una matriz
    public static void imprimirMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }
    }
}