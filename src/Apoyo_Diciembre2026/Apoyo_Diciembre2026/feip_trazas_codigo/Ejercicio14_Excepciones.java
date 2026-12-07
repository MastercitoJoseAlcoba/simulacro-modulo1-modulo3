package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio14_Excepciones {
    public static void main(String[] args) {
        try {
            System.out.println(calcular()); // 65
        } catch (Exception e) {
            System.out.println("Error general"); // No se ejecuta.
        }
    }

    private static int calcular() {
        int valor = 30;
        try {
            valor -= 5; // 25
            valor++; // 26
            valor += Integer.parseInt("10"); // 36
            valor += Integer.parseInt("FEIP"); // Excepcion; valor sigue en 36.
            valor++; // No se ejecuta.
        } catch (NumberFormatException e) {
            valor *= 2; // 72
        } finally {
            valor -= 8; // 64
        }
        valor++; // 65
        return valor;
    }
}
