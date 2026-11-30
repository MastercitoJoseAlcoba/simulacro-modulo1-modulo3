package Apoyo_Diciembre2026.CiclosAnidados;

public class CiclosAnidados {

    // EJERCICIO 1: Histograma de numerales

    public void numeros(int[] arr) {

        // FOR EXTERNO: recorre las posiciones del array.
        // Comienza en 0 porque es un índice.
        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");

            // FOR INTERNO: controla la cantidad de numerales.
            // Comienza en 1 y termina en arr[i].
            for (int j = 1; j <= arr[i]; j++) {

                System.out.print("#");

                // Evita imprimir el último guion.
                if (j < arr[i]) {
                    System.out.print("-");
                }
            }

            // Salto de línea al finalizar cada fila.
            System.out.println();
        }
    }


    // EJERCICIO 2: Triángulo de asteriscos

    public void trianguloAsteriscos(int n) {

        // FOR EXTERNO: controla el número de fila.
        // Comienza en 1 y termina en n.
        for (int i = 1; i <= n; i++) {

            System.out.print(i);

            // FOR INTERNO: controla la cantidad de asteriscos.
            // Comienza en 0 y realiza i iteraciones.
            for (int j = 0; j < i; j++) {

                System.out.print("*");
            }

            // Imprime el número final y cambia de línea.
            System.out.println(i);
        }
    }
}