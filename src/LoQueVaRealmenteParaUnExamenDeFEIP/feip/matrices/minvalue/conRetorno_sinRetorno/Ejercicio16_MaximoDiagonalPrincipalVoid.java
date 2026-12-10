package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio16_MaximoDiagonalPrincipalVoid { // Declarar la clase del ejercicio.

    public void maximoDiagonalPrincipalMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer los índices de la diagonal.
            int valor = matriz[i][i]; // Obtener la celda cuya fila y columna coinciden.
            if (valor > mayor) { // Comparar el elemento diagonal con el máximo.
                mayor = valor; // Actualizar el máximo de la diagonal.
            } // Fin del if.
        } // Fin del for.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
