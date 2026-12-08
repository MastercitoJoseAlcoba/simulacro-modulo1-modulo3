package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio01_ConversionTextoInvalido {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            int numero = Integer.parseInt("Hola");
            System.out.print("B");
        } catch (NumberFormatException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
