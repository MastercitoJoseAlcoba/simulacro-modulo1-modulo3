package LoQueVaRealmenteParaUnExamenDeFEIP.feip.EjerciciosFEIP_Diciembre_Examen.Matriz_INT_VALUE;

public class Ejercicio21_SumarFilasVoid {
    static void main() {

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
            System.out.println("Fila " + i + ": " + suma);

            // Buscamos la fila con mayor suma
            if (suma > mayorSuma) {
                mayorSuma = suma;
                filaMayor = i;
            }
        }

        // Imprimimos la fila con mayor suma
        System.out.println("La fila con mayor suma es la fila "
                + filaMayor + ", con una suma de " + mayorSuma + ".");
    }
}
