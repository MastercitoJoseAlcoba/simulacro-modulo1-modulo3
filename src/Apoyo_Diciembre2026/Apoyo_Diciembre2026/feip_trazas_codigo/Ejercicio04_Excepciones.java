package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio04_Excepciones {
    public static void main(String[] args) {
        // Orden esperado: 1, 2, 5, 6, 7
        System.out.println("Bloque 1");
        try {
            System.out.println("Bloque 2");
            int numero = Integer.parseInt("Java"); // NumberFormatException.
            System.out.println("Bloque 3"); // No se alcanza.
        } catch (ArithmeticException ex) {
            System.out.println("Bloque 4"); // No coincide.
        } catch (Exception e) {
            System.out.println("Bloque 5"); // Captura la excepcion.
        } finally {
            System.out.println("Bloque 6"); // Se ejecuta.
        }
        System.out.println("Bloque 7"); // Continua normalmente.
    }

}
