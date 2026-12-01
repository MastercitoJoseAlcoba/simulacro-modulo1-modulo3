package Apoyo_Diciembre2026.MatricesAvanzadas;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // EJERCICIO 1: Punto Silla.

        int[][] matriz1 = {
                {7, 8, 5},
                {3, 9, 2},
                {6, 4, 1}
        };

        int[] puntoSilla = PuntoSillaMatriz.buscarPuntoSilla(matriz1);

        System.out.println("EJERCICIO 1 - PUNTO SILLA");

        System.out.println("Coordenadas: " +
                Arrays.toString(puntoSilla));

        // EJERCICIO 2: Submatriz de suma máxima.

        int[][] matriz2 = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int k = 2;

        int sumaMaxima =
                SubmatrizSumaMaxima.sumaSubmatrizMaxima(matriz2, k);

        System.out.println("\nEJERCICIO 2 - SUBMATRIZ MAXIMA");

        System.out.println("Suma maxima: " + sumaMaxima);

        // EJERCICIO 3: Rotación de matriz.

        int[][] matriz3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("\nEJERCICIO 3 - ROTACION DE MATRIZ");

        System.out.println("Matriz original:");

        RotacionMatriz.imprimirMatriz(matriz3);

        int[][] rotada = RotacionMatriz.rotarMatriz90(matriz3);

        System.out.println("Matriz rotada:");

        RotacionMatriz.imprimirMatriz(rotada);
    }
}