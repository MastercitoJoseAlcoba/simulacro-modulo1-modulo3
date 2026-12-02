package Apoyo_Diciembre2026.Pilas;

import java.util.Stack;

public class InsertionYExtraccion {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(5);
        pila.push(10);
        pila.push(15);
        pila.pop();
        pila.push(20);
        pila.pop();
        pila.push(25);

        System.out.println("Pila: " + pila);
        int elemento = pila.pop();
        System.out.println("Elemento extraído: " + elemento);
        System.out.println("Pila después de la extracción: " + pila);
    }
}
