package LoQueVaRealmenteParaUnExamenDeFEIP.feip.excepciones.combinadas.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio10 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer la palabra seleccionada.
            String palabra = palabras[indice];

            // Comprobar si contiene el texto, distinguiendo mayúsculas.
            return palabra.contains(texto) ? "Encontrado" : "No encontrado";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
