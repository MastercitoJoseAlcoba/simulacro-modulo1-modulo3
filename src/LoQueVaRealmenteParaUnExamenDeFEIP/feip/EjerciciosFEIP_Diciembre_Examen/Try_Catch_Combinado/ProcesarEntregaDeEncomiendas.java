package LoQueVaRealmenteParaUnExamenDeFEIP.feip.EjerciciosFEIP_Diciembre_Examen.Try_Catch_Combinado;

public class ProcesarEntregaDeEncomiendas {
    public static void main(String[] args) {
        ProcesarEntregaDeEncomiendas procesarEntregaDeEncomiendas = new ProcesarEntregaDeEncomiendas();
        procesarEntregaDeEncomiendas.procesarEntrega(100, new int[]{10, 20}, "0");
        procesarEntregaDeEncomiendas.procesarEntrega(-5, new int[]{10, 20}, "0");
        procesarEntregaDeEncomiendas.procesarEntrega(100, new int[]{10, 20}, "hola");
        procesarEntregaDeEncomiendas.procesarEntrega(100, new int[]{10, 20}, "8");
        procesarEntregaDeEncomiendas.procesarEntrega(100, new int[]{0, 20}, "0");
        procesarEntregaDeEncomiendas.procesarEntrega(100, null, "0");
    }

    public void procesarEntrega(int gramos, int[] cantidades, String texto) {

        try {

            // Validar la cantidad de gramos
            if (gramos <= 0) {
                throw new IllegalArgumentException();
            }

            // Convertir el String a un número entero
            int numero = Integer.parseInt(texto);

            // Acceder a una posición del array
            int valor = cantidades[numero];

            // Realizar una división
            int resultado = gramos / valor;

            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException e) {

            System.out.println("Formato incorrecto");

        } catch (IllegalArgumentException e) {

            System.out.println("Gramos incorrectos");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Posicion incorrecta");

        } catch (ArithmeticException e) {

            System.out.println("Error aritmetico");

        } catch (NullPointerException e) {

            System.out.println("Array nulo");

        } finally {

            System.out.println("Proceso finalizado");
        }
    }
}
