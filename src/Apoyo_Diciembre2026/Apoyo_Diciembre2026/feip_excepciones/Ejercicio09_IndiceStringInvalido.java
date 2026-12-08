package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio09_IndiceStringInvalido {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            String palabra = "Java";
            char letra = palabra.charAt(4);
            System.out.print("B");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
