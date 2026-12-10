package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio10_PosicionMaximoRetorno { // Declarar la clase del ejercicio.

    public int[] posicionMaximo(int[][] matriz) { // Recibir la matriz y devolver int[].
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int fila = 0; // Guardar la fila de la primera celda como posición inicial válida.
        int columna = 0; // Guardar la columna de la primera celda.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas en orden.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas en orden.
                if (matriz[i][j] > mayor) { // Actualizar solo si el valor es estrictamente mayor.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo.
                    fila = i; // Guardar el índice de su fila.
                    columna = j; // Guardar el índice de su columna.
                } // Fin del if; un empate no reemplaza la primera posición.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        int[] resultado = {fila, columna}; // Construir el array con las dos coordenadas.
        
        return resultado; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
