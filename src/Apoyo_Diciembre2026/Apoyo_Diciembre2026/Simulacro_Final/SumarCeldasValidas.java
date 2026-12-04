package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class SumarCeldasValidas {
    public int sumarCeldasValidas(int[][] matriz, int[] filas, int[] columnas) {
        if (matriz == null || filas == null || columnas == null) {
            return 0;
        }
        int suma = 0;
        int limite = Math.min(filas.length, columnas.length);
        for (int i = 0; i < limite; i++) {
            try {
                suma += matriz[filas[i]][columnas[i]];
            } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
                suma += 0;
            }
        }
        return suma;
    }
}
