package LoQueVaRealmenteParaUnExamenDeFEIP.feip.EjerciciosFEIP_Diciembre_Examen.Cadenas;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio51_FiltrarPalabras_AYE_Examen {

    public List<String> filtrarPalabras(List<String> palabras) {

        // Crear una nueva lista para guardar las palabras filtradas
        List<String> resultado = new ArrayList<>();

        // Recorrer cada palabra de la lista original
        for (String palabra : palabras) {

            // Convertir la palabra a minúsculas para poder compararla
            String minuscula = palabra.toLowerCase();

            // Verificar que la palabra contenga tanto la "a" como la "e"
            // El operador && exige que ambas condiciones sean verdaderas
            if (minuscula.contains("a") && minuscula.contains("e")){

                // Agregar la palabra original a la nueva lista
                resultado.add(palabra);
            }
        }

        // Retornar la lista con las palabras que cumplen la condicion
        return resultado;
    }
}
