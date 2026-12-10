package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio16 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Leer el elemento seleccionado.
            int valor = numeros[indice];

            // Guardar el resultado de la división.
            resultado = "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            resultado = "Division por cero";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Fin";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
