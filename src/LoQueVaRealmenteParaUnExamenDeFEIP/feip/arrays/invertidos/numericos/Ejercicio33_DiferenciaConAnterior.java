// Paquete que agrupa ejercicios de numericos.
package LoQueVaRealmenteParaUnExamenDeFEIP.feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio33_DiferenciaConAnterior {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El primer valor no tiene un anterior en el orden invertido.
            if (i == 0) {
                // Copiar el primer valor.
                resultado[i] = valor;
            } else {
                // Leer el anterior desde el array original, no desde resultado.
                int anterior = datos[datos.length - i];
                // Guardar la diferencia.
                resultado[i] = valor - anterior;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
