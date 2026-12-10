package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio15 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] notas) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el mínimo de aprobación.
            int minimo = Integer.parseInt(texto);

            // Rechazar mínimos fuera de 0 a 100.
            if (minimo < 0 || minimo > 100) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Fuera de rango");
            } // Fin del bloque

            // Leer la nota seleccionada.
            int nota = notas[indice];

            // Rechazar notas fuera de 0 a 100.
            if (nota < 0 || nota > 100) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Fuera de rango");
            } // Fin del bloque

            // Comparar con el mínimo.
            return nota >= minimo ? "Aprobado" : "No aprobado";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Minimo invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            return "Fuera de rango";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
