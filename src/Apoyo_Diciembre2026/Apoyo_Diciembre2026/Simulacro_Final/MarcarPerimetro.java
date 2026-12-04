package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class MarcarPerimetro {
    public int[][] marcarPerimetro(int[][] matriz) {
        int[][] resultado = new int[matriz.length][matriz[0].length];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == 0 || i == matriz.length - 1 ||
                    j == 0 || j == matriz[i].length - 1) {
                    resultado[i][j] = 1;
                }
            }
        }
        return resultado;
    }
}
