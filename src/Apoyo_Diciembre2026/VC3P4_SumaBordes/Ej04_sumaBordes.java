package Apoyo_Diciembre2026.VC3P4_SumaBordes;

public class Ej04_sumaBordes {
    public static void main(String[] args) {

        /**
         * Completa  una función llamada sumaBordes que reciba una matriz cuadrada de enteros y un parámetro booleano
         * (true representa la suma de los bordes exteriores de la matriz comenzando por la esquina superior izquierda en
         * sentido horario y false representa la suma en sentido antihorario), calcula la suma de los elementos del borde
         * de la matriz en el sentido dado y devuelve el valor como un entero.
         *
         * La matriz que se recibe se asume siempre es cuadrada.
         *
         * Si matriz = [[1, 2, 3],
         *
         *            [4, 5, 6],
         *
         *             [7, 8, 9]]
         *
         * y sentidoHorario = true, la función debe devolver 40, ya que la suma de los bordes en sentido horario es 1 + 2 + 3 + 6 + 9 + 8 + 7 + 4 = 40.
         *
         * Si sentidoHorario = false, la función debe devolver 40, ya que la suma de los bordes en sentido antihorario es 1 + 4 + 7 + 8 + 9 + 6 + 3 + 2 = 40.
         *
         */

        int [][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        boolean sentidoHorario = true;
        int suma = sumaBordes(matriz, sentidoHorario);
        System.out.println("La suma de los bordes es: " + suma);

    }

    public static int sumaBordes(int[][] matriz, boolean sentidoHorario){
        int suma = 0;
        int n = matriz.length;

        if (sentidoHorario){

            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    if (i == 0 || i == n - 1 || j == 0 || j == n - 1){
                        suma += matriz[i][j];
                    }
                }
            }
        } else {

            for (int i = n - 1; i >= 0; i--){
                for (int j = n - 1; j >= 0; j--){
                    if (i == 0 || i == n - 1 || j == 0 || j == n - 1){
                        suma += matriz[i][j];
                    }
                }
            }
        }
        return suma;
    }
}
