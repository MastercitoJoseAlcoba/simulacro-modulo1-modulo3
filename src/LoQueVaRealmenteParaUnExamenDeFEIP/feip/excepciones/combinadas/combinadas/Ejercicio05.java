package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio05 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el límite.
            int limite = Integer.parseInt(texto);

            // Obtener el valor del array.
            int valor = numeros[indice];

            // Comparar y devolver el mensaje correspondiente.
            return valor > limite ? "Supera limite" : "No supera limite";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Limite invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
