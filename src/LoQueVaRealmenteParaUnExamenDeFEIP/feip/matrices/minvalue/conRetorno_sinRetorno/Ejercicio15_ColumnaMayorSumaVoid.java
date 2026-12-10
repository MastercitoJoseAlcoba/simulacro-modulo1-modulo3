package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio15_ColumnaMayorSumaVoid { // Declarar la clase del ejercicio.

    public void columnaMayorSumaMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma con el menor int.
        int columnaMayor = 0; // Elegir inicialmente la primera columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer las columnas.
            int suma = 0; // Reiniciar el acumulador para cada columna.
            for (int i = 0; i < matriz.length; i++) { // Recorrer las filas de esta columna.
                suma += matriz[i][j]; // Sumar el valor de la celda actual.
            } // Fin del for de filas.
            if (suma > mayorSuma) { // Comparar la suma completa con la mayor anterior.
                mayorSuma = suma; // Actualizar la mayor suma.
                columnaMayor = j; // Guardar el índice de la columna ganadora.
            } // Fin del if; conservar la primera columna en empate.
        } // Fin del for de columnas.
        
        System.out.println("Columna " + columnaMayor + ": " + mayorSuma); // Imprimir el índice y la suma de la columna ganadora.
    } // Fin del método.
} // Fin de la clase.
