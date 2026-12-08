public class Ejercicio05_ReferenciaNull {
    public static void main(String[] args) {
        try {
            System.out.print("A");
            String texto = null;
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
