package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio13_Excepciones {
    public static void main(String[] args) {
        try {
            System.out.println(calcular()); // 30
        } catch (Exception e) {
            System.out.println("Error"); // No se ejecuta.
        }
    }

    private static int calcular() {
        int valor = 20;
        try {
            valor++; // 21
            valor += 5; // 26
            valor += Integer.parseInt("Java"); // Excepcion; valor sigue en 26.
            valor *= 2; // No se ejecuta.
        } catch (NumberFormatException e) {
            valor += 15; // 41
        } finally {
            valor -= 10; // 31
        }
        valor--; // 30
        return valor;
    }
}
