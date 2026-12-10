package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio19_MaximoInteriorVoid { // Declarar la clase del ejercicio.

    public void maximoInteriorMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 1; i < matriz.length - 1; i++) { // Omitir la primera y última fila.
            for (int j = 1; j < matriz[i].length - 1; j++) { // Omitir primera y última columna.
                if (matriz[i][j] > mayor) { // Comparar únicamente las celdas interiores.
                    mayor = matriz[i][j]; // Actualizar el máximo interior.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
