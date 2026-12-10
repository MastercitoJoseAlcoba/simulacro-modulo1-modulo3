package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio07 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a longitud del prefijo.
            int longitud = Integer.parseInt(texto);

            // Seleccionar la palabra.
            String palabra = palabras[indice];

            // Extraer desde cero hasta la longitud exclusiva.
            return "Prefijo: " + palabra.substring(0, longitud);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Longitud invalida";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            return "Longitud fuera de rango";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
