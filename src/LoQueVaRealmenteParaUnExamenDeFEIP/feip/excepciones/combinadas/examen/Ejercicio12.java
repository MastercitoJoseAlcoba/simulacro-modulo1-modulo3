package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio12 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el ajuste a entero.
            int ajuste = Integer.parseInt(texto);

            // Obtener la fila indicada.
            int[] valores = matriz[fila];

            // Inicializar la suma.
            int suma = 0;

            // Recorrer y sumar los elementos.
            for (int valor : valores) {
                // Acumular el valor de esta iteración.
                suma += valor;
            } // Fin del bloque

            // Calcular el promedio entero y agregar el ajuste.
            return "Resultado: " + (suma / valores.length + ajuste);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Ajuste invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Fila invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Fila vacia";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
