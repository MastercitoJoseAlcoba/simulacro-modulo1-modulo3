package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

import java.util.Arrays; // Permite imprimir el contenido de un array.

public class Ejercicio13_MaximosColumnasVoid { // Declarar la clase del ejercicio.

    public void maximosColumnasMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int[] resultado = new int[matriz[0].length]; // Reservar una posición por columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer primero las columnas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo para la columna actual.
            for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas de esta columna.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo de la columna.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de filas.
            resultado[j] = mayor; // Guardar el máximo de la columna terminada.
        } // Fin del for de columnas.
        
        System.out.println(Arrays.toString(resultado)); // Convertir el array a texto e imprimir sus valores.
    } // Fin del método.
} // Fin de la clase.
