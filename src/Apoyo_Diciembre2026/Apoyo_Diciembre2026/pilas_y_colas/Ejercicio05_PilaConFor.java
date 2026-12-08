import java.util.Stack;

public class Ejercicio05_PilaConFor {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        
        for (int i = 1; i <= 4; i++) {
            pila.push(i * 2);
        }
        pila.pop();
        pila.push(10);
        System.out.println(pila);
    }
}
