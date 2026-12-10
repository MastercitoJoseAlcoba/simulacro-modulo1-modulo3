package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio04 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a un índice de carácter.
            int posicion = Integer.parseInt(texto);

            // Seleccionar una cadena.
            String palabra = palabras[indice];

            // Leer el carácter indicado.
            return "Caracter: " + palabra.charAt(posicion);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            return "Indice de cadena invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
