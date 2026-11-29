package Apoyo_Diciembre2026.VC3P5_MayorFilas;

public class Ej05_MayorFilas {
    public static void main(String[] args) {

        /**
         * Debemos completar un procedimiento que recibe como parámetro una matriz bidimensional de números enteros.
         *
         * Lo que se pide es para cada una de sus filas se debe mostrar el mayor elemento que está presente.
         *
         * Se debe mostrar en un mensaje del tipo:
         *
         * Mayor fila:0 es 4
         * Mayor fila:1 es 8
         * Mayor fila:2 es 12
         *
         * Para uno de los test mencionados como ejemplos a seguir.
         *
         * La matriz recibida como parámetro puede ser escalonada o cuadrada.
         *
         */


        int[][] matriz = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        mayorFilas(matriz);

    }

    public static void mayorFilas(int [][] matriz){

        for (int i = 0; i < matriz.length; i++){

            int mayor = matriz[i][0];

            for (int j = 0; j < matriz[i].length; j++){

                if (matriz[i][j] > mayor){
                    mayor = matriz[i][j];
                }
            }

            System.out.println("Mayor fila :" + i + " es " + mayor);

        }
    }
}
