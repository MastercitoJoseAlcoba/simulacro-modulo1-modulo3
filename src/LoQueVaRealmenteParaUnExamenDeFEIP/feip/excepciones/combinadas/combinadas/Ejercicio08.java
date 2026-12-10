package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio08 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el factor.
            int factor = Integer.parseInt(texto);

            // Rechazar factores menores o iguales a cero.
            if (factor <= 0) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Factor no positivo");
            } // Fin del bloque

            // Leer el elemento y multiplicarlo.
            return "Resultado: " + (numeros[indice] * factor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Factor invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            return "Factor no positivo";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
