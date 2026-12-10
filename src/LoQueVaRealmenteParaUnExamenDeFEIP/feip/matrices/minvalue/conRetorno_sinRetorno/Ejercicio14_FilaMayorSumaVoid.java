package LoQueVaRealmenteParaUnExamenDeFEIP.feip.matrices.minvalue.conRetorno_sinRetorno; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio14_FilaMayorSumaVoid { // Declarar la clase del ejercicio.

    public void filaMayorSumaMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma posible encontrada.
        int filaMayor = 0; // Elegir inicialmente la primera fila; los índices empiezan en cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int suma = 0; // Reiniciar el acumulador para la fila actual.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                suma += matriz[i][j]; // Acumular el valor de cada celda.
            } // Fin del for de columnas.
            if (suma > mayorSuma) { // Comparar sumas completas, no celdas individuales.
                mayorSuma = suma; // Guardar la mayor suma encontrada.
                filaMayor = i; // Guardar el índice de la fila ganadora.
            } // Fin del if; en empate se conserva la primera fila.
        } // Fin del for de filas.
        
        System.out.println("Fila " + filaMayor + ": " + mayorSuma); // Imprimir el índice y la suma de la fila ganadora.
    } // Fin del método.
} // Fin de la clase.
