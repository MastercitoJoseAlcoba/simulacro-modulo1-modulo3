package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio04_DivisionEntreCero {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            int divisor = 0;
            int numero = 20 / divisor;
            System.out.print("B");
        } catch (ArithmeticException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
