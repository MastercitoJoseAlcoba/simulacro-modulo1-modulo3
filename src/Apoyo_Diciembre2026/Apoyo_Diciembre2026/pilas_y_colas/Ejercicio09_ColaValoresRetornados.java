import java.util.Queue;
import java.util.LinkedList;

public class Ejercicio09_ColaValoresRetornados {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();
        
        cola.offer(10);
        cola.offer(20);
        cola.offer(30);
        System.out.println(cola.poll());
        System.out.println(cola.peek());
        System.out.println(cola.size());
        System.out.println(cola);
    }
}
