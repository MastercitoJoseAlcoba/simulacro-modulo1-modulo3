package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio18 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int inicio, String texto, int[] numeros) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el extremo final, inclusive.
            int fin = Integer.parseInt(texto);

            // Rechazar intervalos invertidos.
            if (fin < inicio) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Intervalo invertido");
            } // Fin del bloque

            // Inicializar la suma.
            int suma = 0;

            // Recorrer desde inicio hasta fin inclusive y acumular.
            for (int i = inicio; i <= fin; i++) {
                // Acumular el valor de esta iteración.
                suma += numeros[i];
            } // Fin del bloque

            // Guardar la suma.
            resultado = "Resultado: " + suma;
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Fin invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Intervalo invertido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Fin";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
