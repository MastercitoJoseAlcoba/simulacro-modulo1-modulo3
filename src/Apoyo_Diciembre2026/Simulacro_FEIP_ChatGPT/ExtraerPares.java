package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class ExtraerPares {

    public List<Integer> extraerPares(Stack<Integer> pila) {

        List<Integer> resultado = new ArrayList<>();

        int cantidad = pila.size(); // Guardamos el tamaño

        for (int i = 0; i < cantidad; i++) { // Recorremos la pila

            int numero = pila.pop(); // Extraemos el elemento del tope y eliminamos de la misma pila.

            if (numero % 2 == 0) { // Verificamos si el número es par

                resultado.add(numero); // Agregamos el número par al resultado
            }
        }

        return resultado; // Retornamos la lista de números pares
    }
}