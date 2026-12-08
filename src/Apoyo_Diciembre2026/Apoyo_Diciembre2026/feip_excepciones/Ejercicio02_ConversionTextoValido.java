package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio02_ConversionTextoValido {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            int numero = Integer.parseInt("50");
            System.out.print("B");
        } catch (NumberFormatException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
