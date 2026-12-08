import java.util.Queue;
import java.util.LinkedList;

public class Ejercicio08_ColaOperacionesCombinadas {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();
        
        cola.offer(5);
        cola.offer(10);
        cola.offer(15);
        cola.poll();
        cola.offer(20);
        cola.poll();
        cola.offer(25);
        System.out.println(cola);
    }
}
