// Paquete que agrupa ejercicios de cadenas.
package LoQueVaRealmenteParaUnExamenDeFEIP.feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio39_InvertirOrdenYCaracteres {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Crear un StringBuilder para poder invertir los caracteres.
            StringBuilder texto = new StringBuilder(valor);
            // reverse() invierte el contenido; toString() devuelve un String.
            resultado[i] = texto.reverse().toString();

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
