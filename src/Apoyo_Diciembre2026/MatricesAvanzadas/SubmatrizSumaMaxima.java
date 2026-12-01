package Apoyo_Diciembre2026.MatricesAvanzadas;

public class SubmatrizSumaMaxima {

    public static int sumaSubmatrizMaxima(int[][] matriz, int k) {

        // Validar matriz nula, vacía o k inválido.
        if (matriz == null ||
            matriz.length == 0 ||
            k <= 0) {

            return Integer.MIN_VALUE;
        }

        // Validar que las filas no sean nulas o vacías.
        for (int[] fila : matriz) {

            if (fila == null || fila.length == 0) {
                return Integer.MIN_VALUE;
            }
        }

        // Obtener la cantidad de filas y columnas.
        int filas = matriz.length;
        int columnas = matriz[0].length;

        // Validar que k no supere las dimensiones.
        if (k > filas || k > columnas) {
            return Integer.MIN_VALUE;
        }

        // Inicializar con el menor entero posible.
        // Permite trabajar con números negativos.
        int sumaMaxima = Integer.MIN_VALUE;

        // PRIMER FOR: fila inicial de la submatriz.
        for (int i = 0; i <= filas - k; i++) {

            // SEGUNDO FOR: columna inicial.
            for (int j = 0; j <= columnas - k; j++) {

                // Reiniciar la acumuladora para cada bloque.
                int suma = 0;

                // TERCER FOR: recorre las filas del bloque.
                for (int f = i; f < i + k; f++) {

                    // CUARTO FOR: recorre sus columnas.
                    for (int c = j; c < j + k; c++) {

                        // Acumular los valores del bloque.
                        suma += matriz[f][c];
                    }
                }

                // Comparar la suma actual con la máxima.
                if (suma > sumaMaxima) {

                    sumaMaxima = suma;
                }
            }
        }

        // Retornar la mayor suma encontrada.
        return sumaMaxima;
    }
}