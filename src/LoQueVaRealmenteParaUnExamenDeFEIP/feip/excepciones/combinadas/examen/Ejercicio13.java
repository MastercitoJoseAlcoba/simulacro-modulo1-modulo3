package feip.excepciones.examen;

// Importar la interfaz de listas.
import java.util.List;

// Clase independiente del ejercicio.
public class Ejercicio13 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, List<Integer> numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Obtener el elemento con get y convertir Integer a int.
            int valor = numeros.get(indice);

            // Dividir como enteros.
            return "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Divisor invalido";
        } catch (IndexOutOfBoundsException e) {
            // El índice de la lista está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Lista o elemento nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
