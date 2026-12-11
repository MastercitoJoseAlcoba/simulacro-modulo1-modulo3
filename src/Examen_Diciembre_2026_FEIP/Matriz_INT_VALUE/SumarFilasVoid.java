package Examen_Diciembre_2026_FEIP.Matriz_INT_VALUE;

public class SumarFilasVoid {
    public static void main(String[] args) {

    }

    public void sumarFilas(int[][] matriz) {

        // Guarda la mayor suma encontrada
        int mayorSuma = Integer.MIN_VALUE;

        // Guarda el índice de la fila mayor
        int filaMayor = 0;

        // Recorremos las filas
        for (int i = 0; i < matriz.length; i++) {

            // Reiniciamos la suma para cada fila
            int suma = 0;

            // Recorremos las columnas
            for (int j = 0; j < matriz[i].length; j++) {

                suma += matriz[i][j];
            }

            // Imprimimos la suma de cada fila
            // Formato de salida: Fila indice: suma
            System.out.println("Fila " + i + ": " + suma);

            // Buscamos la fila con mayor suma
            if (suma > mayorSuma) {
                mayorSuma = suma;
                filaMayor = i;
            }
        }

        // Imprimimos la fila con mayor suma.
        // Formato de salida: La fila con mayor suma es la fila indice, con una suma de valor.
        System.out.println("La fila con mayor suma es la fila "
                + filaMayor + ", con una suma de " + mayorSuma + ".");
    }
}
