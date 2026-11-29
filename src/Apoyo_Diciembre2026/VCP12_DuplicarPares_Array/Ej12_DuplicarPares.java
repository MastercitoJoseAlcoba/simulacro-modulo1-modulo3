package Apoyo_Diciembre2026.VCP12_DuplicarPares_Array;

public class Ej12_DuplicarPares {
    public static void main(String[] args) {

        /**
         * Completa una función llamada duplicarPares que reciba un arreglo de números enteros y devuelva otro arreglo
         * con los números del arreglo original, pero duplicando los números pares.
         *
         * duplicarPares([1, 2, 3, 4, 5]) me devuelve el arreglo:
         *
         * [1, 4, 3, 8, 5]
         *
         *
         * No debes incluir el método main, solo completar la lógica del método.
         * No debes probar el método con llamadas, de eso se encarga CodeRunner, solo completar la lógica del método.
         *
         */


        int [] arr = {1, 2, 3, 4, 5, 6};
        int [] resultado = duplicarPares(arr);
        System.out.println("El resultado es: ");
        for (int i = 0; i < resultado.length; i++){
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }

    public static int [] duplicarPares(int[] arr){

        int [] resultado = new int [arr.length];

        for (int i = 0; i < arr.length; i++){

            if (arr[i] % 2 == 0){
                resultado[i] = arr[i] * 2;
            } else {
                resultado[i] = arr[i];
            }
        }

        return resultado;
    }
}
