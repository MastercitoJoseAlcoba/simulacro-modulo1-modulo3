// Paquete que agrupa ejercicios de numericos.
package LoQueVaRealmenteParaUnExamenDeFEIP.feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio35_InvertirSoloImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (int valor : datos) {
            // Comprobar si el número es impar.
            if (valor % 2 != 0) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        int[] resultado = new int[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            int valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (valor % 2 != 0) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
