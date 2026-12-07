package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.Stack;
public class Ejercicio12_Stack {
    public static void main(String[] args) {
        Stack<Integer> numeros = new Stack<>();
        numeros.push(10); // [10]
        numeros.push(20); // [10, 20]
        numeros.push(30); // [10, 20, 30]
        numeros.pop(); // Elimina 30.
        numeros.push(40); // [10, 20, 40]
        System.out.println(numeros.peek()); // 40, sin eliminar.
        numeros.push(50); // [10, 20, 40, 50]
        System.out.println(numeros.pop()); // 50, lo elimina.
        numeros.pop(); // Elimina 40.
        numeros.push(60); // [10, 20, 60]
        System.out.println(numeros);
    }

}
