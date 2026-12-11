package LoQueVaRealmenteParaUnExamenDeFEIP.feip.EjerciciosFEIP_Diciembre_Examen.Cadenas;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio52_FiltrarCadenas_AyE_ConMainIncluido {
    public static void main(String[] args) {
        List<String> palabras = new ArrayList<>();
        palabras.add("Hola");
        palabras.add("Mundo");
        palabras.add("Java");
        palabras.add("Programación");
        palabras.add("Ejemplo");

        List<String> resultado = filtrarCadenas(palabras);
        System.out.println(resultado);

    }

    public static List<String> filtrarCadenas(List<String> palabras) {

        // Creamos una nueva lista
        List<String> resultado = new ArrayList<>();

        // Recorremos la lista original
        for (String palabra : palabras) {

            // Convertimos la palabra a minúsculas
            String minuscula = palabra.toLowerCase();

            // Comprobamos si contiene "a" o "e"
            if (minuscula.contains("a") || minuscula.contains("e")) {

                // Agregamos la palabra original
                resultado.add(palabra);
            }
        }

        return resultado;
    }
}
