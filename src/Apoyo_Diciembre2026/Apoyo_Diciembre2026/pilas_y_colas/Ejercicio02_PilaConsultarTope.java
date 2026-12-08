import java.util.Stack;

public class Ejercicio02_PilaConsultarTope {
    public static void main(String[] args) {
        Stack<String> pila = new Stack<>();
        
        pila.push("A");
        pila.push("B");
        pila.push("C");
        System.out.println(pila.peek());
        System.out.println(pila);
    }
}
