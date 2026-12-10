package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio19 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] saldos) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el monto de retiro.
            int retiro = Integer.parseInt(texto);

            // Leer el saldo seleccionado.
            int saldo = saldos[indice];

            // Rechazar montos no positivos o mayores al saldo.
            if (retiro <= 0 || retiro > saldo) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Retiro invalido");
            } // Fin del bloque

            // Calcular el saldo restante sin modificar el array.
            resultado = "Saldo: " + (saldo - retiro);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Monto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Retiro invalido";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Operacion finalizada";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
