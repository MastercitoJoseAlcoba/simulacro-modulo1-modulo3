import java.util.Queue;
import java.util.LinkedList;

public class Ejercicio10_ColaConFor {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();
        
        for (int i = 1; i <= 4; i++) {
            cola.offer(i * 3);
        }
        cola.poll();
        cola.offer(15);
        System.out.println(cola);
    }
}
