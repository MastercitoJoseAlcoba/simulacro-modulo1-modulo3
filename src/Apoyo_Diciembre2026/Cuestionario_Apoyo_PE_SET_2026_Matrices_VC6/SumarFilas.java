package Apoyo_Diciembre2026.Cuestionario_Apoyo_PE_SET_2026_Matrices_VC6;

public class SumarFilas {

    public void sumarFilas(int[][] matriz) {

        int mayorSuma = Integer.MIN_VALUE;
        int filaMayor = 0;

        for (int i = 0; i < matriz.length; i++) {

            int suma = 0;

            for (int j = 0; j < matriz[i].length; j++) {

                suma += matriz[i][j];
            }

            System.out.println("Fila " + i + ": " + suma);

            if (suma > mayorSuma) {
                mayorSuma = suma;
                filaMayor = i;
            }
        }

        System.out.println("La fila con mayor suma es la fila "
                + filaMayor + ", con una suma de " + mayorSuma + ".");
    }
}