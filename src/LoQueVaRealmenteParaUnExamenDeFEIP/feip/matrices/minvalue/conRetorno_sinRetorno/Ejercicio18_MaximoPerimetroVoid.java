package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio18_MaximoPerimetroVoid { // Declarar la clase del ejercicio.

    public void maximoPerimetroMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila.
                if (i == 0 || i == matriz.length - 1 || // Primera o última fila.
                    j == 0 || j == matriz[i].length - 1) { // Primera o última columna.
                    if (matriz[i][j] > mayor) { // Comparar solo si la celda está en el borde.
                        mayor = matriz[i][j]; // Actualizar el máximo del perímetro.
                    } // Fin del if de comparación.
                } // Fin del if del perímetro.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
