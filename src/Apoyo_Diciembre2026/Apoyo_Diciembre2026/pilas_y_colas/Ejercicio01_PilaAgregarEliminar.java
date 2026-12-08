import java.util.Stack;

public class Ejercicio01_PilaAgregarEliminar {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.pop();
        System.out.println(pila);
    }
}
