package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.examen.EjemploASeguir;

public class ProcesarDatos {

    public void procesarDatos(int indice, String texto, int[] numeros) {

        try {

            // Convertimos el String a int
            int divisor = Integer.parseInt(texto);

            // Obtenemos el elemento del array
            int valor = numeros[indice];

            // Realizamos la operacion
            int resultado = valor / divisor;

            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException e) {

            System.out.println("Numero invalido");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Indice incorrecto");

        } catch (ArithmeticException e) {

            System.out.println("Division entre cero");

        } catch (NullPointerException e) {

            System.out.println("Array nulo");

        } finally {

            System.out.println("Proceso finalizado");
        }
    }
}