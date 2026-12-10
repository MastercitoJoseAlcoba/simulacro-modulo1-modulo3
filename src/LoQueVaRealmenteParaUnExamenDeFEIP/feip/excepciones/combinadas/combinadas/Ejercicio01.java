package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio01 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a entero, sin recortar espacios.
            int divisor = Integer.parseInt(texto);

            // Leer el elemento en la posición indicada.
            int valor = numeros[indice];

            // Dividir como enteros y devolver el resultado.
            return "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
