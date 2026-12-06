package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class ExtraerPares {

    public List<Integer> extraerPares(Stack<Integer> pila) {

        List<Integer> resultado = new ArrayList<>();

        int cantidad = pila.size();

        for (int i = 0; i < cantidad; i++) {

            int numero = pila.pop();

            if (numero % 2 == 0) {

                resultado.add(numero);
            }
        }

        return resultado;
    }
}