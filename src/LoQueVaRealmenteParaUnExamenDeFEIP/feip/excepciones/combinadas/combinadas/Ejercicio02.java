package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio02 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer el valor del array.
            int valor = numeros[indice];

            // Convertir el texto a entero.
            int extra = Integer.parseInt(texto);

            // Devolver la suma.
            return "Resultado: " + (valor + extra);
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
