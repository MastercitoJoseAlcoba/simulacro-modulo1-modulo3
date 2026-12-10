package feip.excepciones.examen;

// Importar la interfaz de listas.
import java.util.List;

// Clase independiente del ejercicio.
public class Ejercicio14 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, List<String> datos) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer la cadena indicada y convertirla.
            int valor = Integer.parseInt(datos.get(indice));

            // Convertir el ajuste.
            int ajuste = Integer.parseInt(texto);

            // Devolver la suma.
            return "Resultado: " + (valor + ajuste);
        } catch (IndexOutOfBoundsException e) {
            // El índice de la lista está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Lista nula";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Numero invalido";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
