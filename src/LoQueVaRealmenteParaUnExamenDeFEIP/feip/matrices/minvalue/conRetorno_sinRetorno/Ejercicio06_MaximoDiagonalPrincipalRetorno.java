package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio06_MaximoDiagonalPrincipalRetorno { // Declarar la clase del ejercicio.

    public int maximoDiagonalPrincipal(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer los índices de la diagonal.
            int valor = matriz[i][i]; // Obtener la celda cuya fila y columna coinciden.
            if (valor > mayor) { // Comparar el elemento diagonal con el máximo.
                mayor = valor; // Actualizar el máximo de la diagonal.
            } // Fin del if.
        } // Fin del for.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
