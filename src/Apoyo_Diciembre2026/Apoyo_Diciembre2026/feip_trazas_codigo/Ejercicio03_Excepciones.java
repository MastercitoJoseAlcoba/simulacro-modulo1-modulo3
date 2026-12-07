package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio03_Excepciones {
    public static void main(String[] args) {
        // Orden esperado: 1, 2, 4, 6, 7
        System.out.println("Bloque 1");
        try {
            System.out.println("Bloque 2");
            int[] numeros = {10, 20, 30};
            System.out.println(numeros[5]); // Indice inexistente.
            System.out.println("Bloque 3"); // No se alcanza.
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Bloque 4"); // Captura la excepcion.
        } catch (Exception e) {
            System.out.println("Bloque 5"); // No se ejecuta.
        } finally {
            System.out.println("Bloque 6"); // Se ejecuta.
        }
        System.out.println("Bloque 7"); // Continua normalmente.
    }

}
