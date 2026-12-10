package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio20 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir texto a divisor entero.
            int divisor = Integer.parseInt(texto);

            // Rechazar divisores negativos mediante throw.
            if (divisor < 0) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Divisor negativo");
            } // Fin del bloque

            // Seleccionar la fila.
            int[] valores = matriz[fila];

            // Inicializar la suma.
            int suma = 0;

            // Dividir cada valor y acumular los cocientes enteros.
            for (int valor : valores) {
                // Acumular el valor de esta iteración.
                suma += valor / divisor;
            } // Fin del bloque

            // Guardar el resultado.
            resultado = "Resultado: " + suma;
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Divisor negativo";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Fila invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            resultado = "Division por cero";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Control finalizado";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
