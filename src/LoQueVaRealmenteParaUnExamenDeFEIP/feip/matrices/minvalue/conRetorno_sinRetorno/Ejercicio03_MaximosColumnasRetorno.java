package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio03_MaximosColumnasRetorno { // Declarar la clase del ejercicio.

    public int[] maximosColumnas(int[][] matriz) { // Recibir la matriz y devolver int[].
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
        
        return resultado; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
