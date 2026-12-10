package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio11 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a columna.
            int columna = Integer.parseInt(texto);

            // Acceder a la celda.
            int valor = matriz[fila][columna];

            // Dividir 100 por el valor de la celda.
            return "Resultado: " + (100 / valor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Columna invalida";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Posicion invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
