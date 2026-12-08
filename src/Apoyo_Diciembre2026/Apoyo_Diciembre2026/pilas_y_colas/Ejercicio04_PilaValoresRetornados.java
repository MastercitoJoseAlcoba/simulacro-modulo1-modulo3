import java.util.Stack;

public class Ejercicio04_PilaValoresRetornados {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println(pila.pop());
        System.out.println(pila.peek());
        System.out.println(pila.size());
        System.out.println(pila);
    }
}
