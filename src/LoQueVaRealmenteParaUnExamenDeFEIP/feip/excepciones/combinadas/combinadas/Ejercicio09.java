package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio09 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Obtener el valor seleccionado.
            int valor = numeros[indice];

            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Calcular el resto con el operador módulo.
            return "Resto: " + (valor % divisor);
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Divisor invalido";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
