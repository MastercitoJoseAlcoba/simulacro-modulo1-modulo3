package Apoyo_Diciembre2026.VC3P1_PuntoSillaEnUnaMatriz.PuntoSillaEstricto.SinMain;

public class PuntoSillaMatriz {

    public static int[][] buscarPuntoSilla(int[][] matriz) {

        if (matriz == null || matriz.length == 0 || matriz[0].length == 0) {
            return null;
        }

        for (int i = 0; i < matriz.length; i++) {

            int minimo = Integer.MAX_VALUE;
            int indiceMinimo = -1;
            boolean esMinUnico = true;

            for (int j = 0; j < matriz[i].length; j++) {

                if (indiceMinimo == -1 || matriz[i][j] < minimo) {
                    minimo = matriz[i][j];
                    indiceMinimo = j;
                    esMinUnico = true;

                } else if (matriz[i][j] == minimo) {
                    esMinUnico = false;
                }
            }

            boolean esMayorEstricto = true;

            for (int k = 0; k < matriz.length; k++) {

                if (k != i && matriz[k][indiceMinimo] >= minimo) {
                    esMayorEstricto = false;
                    break;
                }
            }

            if (esMinUnico && esMayorEstricto) {
                return new int[][]{{i, indiceMinimo}};
            }
        }

        return null;
    }
}