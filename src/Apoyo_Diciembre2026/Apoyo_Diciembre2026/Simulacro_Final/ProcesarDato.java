package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class ProcesarDato {
    public int procesarDato(String[] nombres, int[][] matriz,
                            String textoNumero, int a, int b,
                            int posNombre, int fila, int columna) {
        int total = 0;
        try {
            total += nombres[posNombre].length();
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            total += 0;
        }
        try {
            total += Integer.parseInt(textoNumero);
        } catch (NumberFormatException e) {
            total += 0;
        }
        try {
            total += a / b;
        } catch (ArithmeticException e) {
            total += 0;
        }
        try {
            total += matriz[fila][columna];
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            total += 0;
        }
        return total;
    }
}
