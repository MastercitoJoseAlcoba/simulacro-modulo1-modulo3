package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class SumarDiagonalValida {
    public static int sumarDiagonalValida(int[][] matriz) {
        if (matriz == null) {
            return 0;
        }
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] != null && i < matriz[i].length) {
                suma += matriz[i][i];
            }
        }
        return suma;
    }
}
