package Apoyo_Diciembre2026.VC3P4_SumaBordes;

public class BordesMatrices {

    public static void main(String[] args) {

        int[][] matriz = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        System.out.println("Suma de bordes: " + sumaBordes(matriz));

        System.out.println("\nBordes con numerales:");
        imprimirBordes(matriz);
    }


    // EJERCICIO 1: Sumar los bordes de una matriz

    public static int sumaBordes(int[][] matriz) {

        int suma = 0;

        // FOR EXTERNO: recorre las filas.
        for (int i = 0; i < matriz.length; i++) {

            // FOR INTERNO: recorre las columnas.
            for (int j = 0; j < matriz[i].length; j++) {

                if (i == 0 ||                           // Superior
                        i == matriz.length - 1 ||       // Inferior
                        j == 0 ||                       // Izquierdo
                        j == matriz[i].length - 1) {    // Derecho

                    suma += matriz[i][j];
                }
            }
        }

        return suma;
    }


    // EJERCICIO 2: Imprimir los bordes con #

    public static void imprimirBordes(int[][] matriz) {

        // FOR EXTERNO: recorre las filas.
        for (int i = 0; i < matriz.length; i++) {

            // FOR INTERNO: recorre las columnas.
            for (int j = 0; j < matriz[i].length; j++) {

                if (i == 0 ||                           // Superior
                        i == matriz.length - 1 ||       // Inferior
                        j == 0 ||                       // Izquierdo
                        j == matriz[i].length - 1) {    // Derecho

                    System.out.print("# ");

                } else {
                    System.out.print("  ");
                }
            }

            // Salto de línea al finalizar cada fila.
            System.out.println();
        }
    }
}