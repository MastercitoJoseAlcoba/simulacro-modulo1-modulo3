package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_excepciones;

public class Ejercicio06_StringValido {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            String texto = "Java";
            int longitud = texto.length();
            System.out.print("B");
        } catch (NullPointerException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.print("E");
    }
}
