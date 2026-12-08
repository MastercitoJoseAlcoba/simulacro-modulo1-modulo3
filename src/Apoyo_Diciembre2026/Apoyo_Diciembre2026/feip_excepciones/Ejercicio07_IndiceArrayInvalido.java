package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio07_IndiceArrayInvalido {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            int[] numeros = {10, 20, 30};
            int valor = numeros[3];
            System.out.print("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
