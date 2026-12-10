package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio17 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto en posición interna.
            int posicion = Integer.parseInt(texto);

            // Leer la palabra y extraer el carácter.
            resultado = "Caracter: " + palabras[indice].charAt(posicion);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            resultado = "Indice de cadena invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Dato nulo";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Proceso terminado";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
