package Apoyo_Diciembre2026.Cuestionario_Apoyo_PE_SET_2026_Matrices_VC6;

public class SumarFilas {

    public void sumarFilas(int[][] matriz) {

        int mayorSuma = Integer.MIN_VALUE; // Guarda la mayor suma encontrada
        int filaMayor = 0; // Guarda el índice de la fila ganadora

        // Recorrer las filas
        for (int i = 0; i < matriz.length; i++) {

            int suma = 0;

            // Recorrer las columnas de la fila actual y sumarlas
            for (int j = 0; j < matriz[i].length; j++) {

                suma += matriz[i][j];
            }

            // Fila indice: suma (Concatenar)
            System.out.println("Fila " + i + ": " + suma);

            // Buscar la mayor suma
            if (suma > mayorSuma) {
                mayorSuma = suma;
                filaMayor = i;
            }
        }

        // La fila con mayor suma és la fila 1, con una suma de 10. (Concatenar)
        System.out.println("La fila con mayor suma es la fila "
                + filaMayor + ", con una suma de " + mayorSuma + ".");
    }
}