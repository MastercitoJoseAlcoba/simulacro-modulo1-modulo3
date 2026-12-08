import java.util.Stack;

public class Ejercicio03_PilaOperacionesCombinadas {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        
        pila.push(5);
        pila.push(10);
        pila.push(15);
        pila.pop();
        pila.push(20);
        pila.pop();
        pila.push(30);
        System.out.println(pila);
    }
}
