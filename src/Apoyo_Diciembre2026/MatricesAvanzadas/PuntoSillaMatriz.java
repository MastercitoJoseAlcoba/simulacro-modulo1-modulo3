package Apoyo_Diciembre2026.MatricesAvanzadas;

public class PuntoSillaMatriz {

    public static int[] buscarPuntoSilla(int[][] matriz) {

        // Validación de matriz nula o vacía.
        if (matriz == null ||
            matriz.length == 0 ||
            matriz[0].length == 0) {

            return null;
        }

        // PRIMER FOR: recorre las filas.
        for (int i = 0; i < matriz.length; i++) {

            // SEGUNDO FOR: recorre las columnas.
            for (int j = 0; j < matriz[i].length; j++) {

                // Elemento que vamos a comprobar.
                int candidato = matriz[i][j];

                // Variables bandera.
                boolean esMenor = true;
                boolean esMayor = true;

                // TERCER FOR: recorre la FILA.
                // i permanece fija y k cambia.
                for (int k = 0; k < matriz[i].length; k++) {

                    // k != j evita comparar consigo mismo.
                    // Si existe otro menor o igual,
                    // no es el menor estricto.
                    if (k != j && matriz[i][k] <= candidato) {

                        esMenor = false;
                        break;
                    }
                }

                // CUARTO FOR: recorre la COLUMNA.
                // j permanece fija y k cambia.
                for (int k = 0; k < matriz.length; k++) {

                    // k != i evita comparar consigo mismo.
                    // Si existe otro mayor o igual,
                    // no es el mayor estricto.
                    if (k != i && matriz[k][j] >= candidato) {

                        esMayor = false;
                        break;
                    }
                }

                // Ambas condiciones deben ser verdaderas.
                if (esMenor && esMayor) {

                    // Retornamos las coordenadas.
                    return new int[]{i, j};
                }
            }
        }

        // No se encontró ningún punto silla.
        return null;
    }
}