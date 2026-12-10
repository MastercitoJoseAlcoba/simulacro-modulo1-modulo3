package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio07_MaximoDiagonalSecundariaRetorno { // Declarar la clase del ejercicio.

    public int maximoDiagonalSecundaria(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int n = matriz.length; // Guardar el tamaño de la matriz cuadrada.
        for (int i = 0; i < n; i++) { // Recorrer cada fila de la diagonal.
            int j = n - 1 - i; // Calcular la columna desde la derecha hacia la izquierda.
            int valor = matriz[i][j]; // Leer la celda correspondiente de la diagonal.
            if (valor > mayor) { // Comparar el valor con el máximo guardado.
                mayor = valor; // Actualizar el máximo.
            } // Fin del if.
        } // Fin del for.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
