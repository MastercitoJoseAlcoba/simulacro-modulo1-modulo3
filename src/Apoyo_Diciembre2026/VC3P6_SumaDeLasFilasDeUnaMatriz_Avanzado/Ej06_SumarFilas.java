package Apoyo_Diciembre2026.VC3P6_SumaDeLasFilasDeUnaMatriz_Avanzado;

public class Ej06_SumarFilas {
    public static void main(String[] args) {
        /**
         * Ejercicio: suma de las filas de una matriz
         * Complete el método sumarFilas .
         *
         * El método recibe como parámetro una matriz de números enteros y debe recorrer cada una de sus filas para calcular
         * la suma de sus elementos.
         *
         * Por cada fila de la matriz deberá mostrar:
         *
         * El índice de la fila.
         * La suma de todos los elementos contenidos en esa fila.
         * Una vez finalizado el recorrido de la matriz, deberá mostrar:
         *
         * El índice de la fila que obtuvo la suma más alta.
         * El valor de dicha suma.
         * Firma del método
         * public  void sumarFilas(int[][] matriz) {
         *     // Complete el metodo
         * }
         * Consideraciones
         * La matriz puede ser rectangular o escalonada.
         * Una matriz escalonada puede tener filas con diferentes cantidades de elementos.
         * Cada fila debe recorrerse utilizando su propia longitud.
         * Los números de la matriz pueden ser positivos, negativos o cero.
         * Si una fila está vacía, su suma debe considerarse igual a 0.
         * Si dos o más filas tienen la misma suma máxima, debe informarse el índice de la primera fila que alcanzó dicha suma.
         * Si todas las sumas son negativas, igualmente deberá determinarse cuál es la mayor.
         * No debe asumirse que todas las filas poseen la misma cantidad de columnas.
         * Importante: para recorrer una matriz escalonada, la cantidad de elementos de cada fila debe obtenerse a partir de la longitud de esa fila.
         * Ejemplo
         * Considere la siguiente matriz escalonada:
         *
         * int[][] matriz = {
         *     {3, -1, 4},
         *     {10},
         *     {2, 2, 2, 2},
         *     {-5, -1}
         * };
         *
         */


        int[][] matriz = {
                {3, -1, 4},
                {10},
                {2, 2, 2, 2},
                {-5, -1}
        };

        sumarFilas(matriz);

    }

    public static void sumarFilas(int[][] matriz) {
        if (matriz == null || matriz.length == 0) {
            return;
        }

        int mayor = Integer.MIN_VALUE;
        int filaMayor = 0;

        for (int i = 0; i < matriz.length; i++) {

            int suma = 0;

            for (int j = 0; j < matriz[i].length; j++) {

                suma += matriz[i][j];
            }

            System.out.println("Fila " + i + ": " + suma);

            if (suma > mayor) {
                mayor = suma;
                filaMayor = i;
            }
        }

        System.out.println("La fila con mayor suma es la fila "
                + filaMayor + ", con una suma de " + mayor + ".");
    }
}
