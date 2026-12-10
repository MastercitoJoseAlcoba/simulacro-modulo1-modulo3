// Paquete que agrupa ejercicios de numericos.
package LoQueVaRealmenteParaUnExamenDeFEIP.feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio27_FahrenheitACelsius {

    // Recibe un array de double y devuelve un nuevo array de double.
    public double[] invertir(double[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        double[] resultado = new double[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            double valor = datos[datos.length - 1 - i];

            // Restar 32 y multiplicar por 5/9 usando decimales.
            resultado[i] = (valor - 32) * 5.0 / 9.0;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
