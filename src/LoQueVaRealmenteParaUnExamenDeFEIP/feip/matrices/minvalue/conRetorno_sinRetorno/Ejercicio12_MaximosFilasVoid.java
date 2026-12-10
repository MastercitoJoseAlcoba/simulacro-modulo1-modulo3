package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

import java.util.Arrays; // Permite imprimir el contenido de un array.

public class Ejercicio12_MaximosFilasVoid { // Declarar la clase del ejercicio.

    public void maximosFilasMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int[] resultado = new int[matriz.length]; // Reservar una posición por fila.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo al comenzar cada fila.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                if (matriz[i][j] > mayor) { // Verificar si aparece un valor superior.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo de la fila.
                } // Fin del if.
            } // Fin del for de columnas.
            resultado[i] = mayor; // Guardar el máximo al terminar la fila.
        } // Fin del for de filas.
        
        System.out.println(Arrays.toString(resultado)); // Convertir el array a texto e imprimir sus valores.
    } // Fin del método.
} // Fin de la clase.
