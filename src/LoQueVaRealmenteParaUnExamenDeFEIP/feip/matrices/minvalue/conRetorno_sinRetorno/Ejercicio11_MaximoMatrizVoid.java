package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio11_MaximoMatrizVoid { // Declarar la clase del ejercicio.

    public void maximoMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Iniciar con el menor int posible, no con cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila actual.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo guardado.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
