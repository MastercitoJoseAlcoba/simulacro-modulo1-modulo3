import java.util.Queue;
import java.util.LinkedList;

public class Ejercicio06_ColaAgregarRetirar {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();
        
        cola.offer(10);
        cola.offer(20);
        cola.offer(30);
        cola.poll();
        System.out.println(cola);
    }
}
